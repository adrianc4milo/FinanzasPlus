// MOSTRAR LAS PANTALLAS


function mostrarLogin() {
    document.getElementById("bienvenida").classList.add("oculto");
    document.getElementById("registro").classList.add("oculto");
    document.getElementById("login").classList.remove("oculto");
}

function mostrarRegistro() {
    document.getElementById("bienvenida").classList.add("oculto");
    document.getElementById("login").classList.add("oculto");
    document.getElementById("registro").classList.remove("oculto");
}

function mostrarBienvenida() {
    document.getElementById("login").classList.add("oculto");
    document.getElementById("registro").classList.add("oculto");
    document.getElementById("bienvenida").classList.remove("oculto");
}



// REGISTRO DE USUARIO


document.getElementById("formRegistro").addEventListener("submit", async function(event) {
    event.preventDefault();

    const usuario = {
        nombre: document.getElementById("nombreRegistro").value,
        correo: document.getElementById("correoRegistro").value,
        contrasena: document.getElementById("contrasenaRegistro").value
    };

    try {
        const respuesta = await fetch("/api/usuarios/registro", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(usuario)
        });

        const mensaje = await respuesta.text();

        document.getElementById("mensajeRegistro").textContent = mensaje;

        if (respuesta.ok) {
            document.getElementById("formRegistro").reset();
        }

    } catch (error) {
        console.error(error);
        document.getElementById("mensajeRegistro").textContent =
            "No fue posible conectar con el servidor.";
    }
});



// INICIO DE SESIÓN


document.getElementById("formLogin").addEventListener("submit", async function(event) {
    event.preventDefault();

    const datos = {
        correo: document.getElementById("correoLogin").value,
        contrasena: document.getElementById("contrasenaLogin").value
    };

    try {
        const respuesta = await fetch("/api/usuarios/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(datos)
        });

        if (!respuesta.ok) {
            document.getElementById("mensajeLogin").textContent =
                "Correo o contraseña incorrectos.";
            return;
        }

        const usuario = await respuesta.json();

        localStorage.setItem("usuarioId", usuario.idUsuario);
        localStorage.setItem("usuarioNombre", usuario.nombre);
        localStorage.setItem("usuarioCorreo", usuario.correo);

        document.getElementById("nombreUsuario").textContent =
            "Nombre: " + usuario.nombre;

        document.getElementById("correoUsuario").textContent =
            "Correo: " + usuario.correo;

        document.getElementById("bienvenida").classList.add("oculto");
        document.getElementById("login").classList.add("oculto");
        document.getElementById("registro").classList.add("oculto");
        document.getElementById("panel").classList.remove("oculto");

        await cargarCuentas();
        await cargarResumenIngresosGastos();
        await cargarMovimientos();

        document.getElementById("formLogin").reset();
        document.getElementById("mensajeLogin").textContent = "";

    } catch (error) {
        console.error("Error al iniciar sesión:", error);
        document.getElementById("mensajeLogin").textContent =
            "No fue posible iniciar sesión.";
    }
});




// MENÚ LATERAL


function alternarMenu() {
    document.getElementById("menuLateral").classList.toggle("activo");
}



// CAMBIAR ENTRE SECCIONES

async function cambiarSeccion(seccion) {

    const secciones = [
        "inicio",
        "cuentas",
        "categorias",
        "movimientos"
    ];

    // Ocultar todas las secciones
    secciones.forEach(function(nombre) {
        const elemento = document.getElementById("seccion-" + nombre);

        if (elemento) {
            elemento.classList.add("oculto");
        }
    });

    // Mostrar la sección seleccionada
    const seleccionada = document.getElementById("seccion-" + seccion);

    if (seleccionada) {
        seleccionada.classList.remove("oculto");
    }

    // Cerrar el menú lateral
    document.getElementById("menuLateral").classList.remove("activo");

    // Cargar los datos
    if (seccion === "cuentas") {
        await cargarCuentas();
    }

    if (seccion === "categorias") {
        await cargarCategoriasLista();
    }

    if (seccion === "movimientos") {
        await prepararMovimientos();
        await cargarMovimientos();
    }

    if (seccion === "inicio") {
        await cargarCuentas();
        await cargarMovimientos();
    }
}


// CERRAR SESIÓN


function cerrarSesion() {

    localStorage.removeItem("usuarioId");
    localStorage.removeItem("usuarioNombre");
    localStorage.removeItem("usuarioCorreo");

    document.getElementById("panel").classList.add("oculto");
    document.getElementById("bienvenida").classList.remove("oculto");
}



// CONSULTAR CUENTAS


async function cargarCuentas() {

    const idUsuario = localStorage.getItem("usuarioId");

    try {
        const respuesta = await fetch("/api/cuentas/usuario/" + idUsuario);

        if (!respuesta.ok) {
            throw new Error("No se pudieron consultar las cuentas.");
        }

        const cuentas = await respuesta.json();

        const lista = document.getElementById("listaCuentas");
        lista.innerHTML = "";

        let saldoTotal = 0;

        cuentas.forEach(function(cuenta) {

            saldoTotal += Number(cuenta.saldoInicial || 0);

            const tarjeta = document.createElement("div");
            tarjeta.className = "cuenta-item";

            const nombre = document.createElement("h3");
            nombre.textContent = cuenta.nombre;

            const tipo = document.createElement("p");
            tipo.textContent = "Tipo: " + cuenta.tipoCuenta;

            const saldo = document.createElement("p");
            saldo.textContent = "Saldo: $" +
                Number(cuenta.saldoInicial || 0).toLocaleString("es-CO");

            tarjeta.append(nombre, tipo, saldo);
            lista.appendChild(tarjeta);
        });

        document.getElementById("saldoTotal").textContent =
            "$" + saldoTotal.toLocaleString("es-CO");

        if (cuentas.length === 0) {
            lista.textContent = "Todavía no tienes cuentas registradas.";
        }

    } catch (error) {
        console.error(error);
        document.getElementById("listaCuentas").textContent =
            "No fue posible cargar las cuentas.";
    }
}



// REGISTRAR UNA CUENTA


document.getElementById("formCuenta").addEventListener("submit", async function(event) {
    event.preventDefault();

    const cuenta = {
        nombre: document.getElementById("nombreCuenta").value,
        tipoCuenta: document.getElementById("tipoCuenta").value,
        moneda: "COP",
        saldoInicial: Number(document.getElementById("saldoCuenta").value),
        descripcion: document.getElementById("descripcionCuenta").value,
        usuario: {
            idUsuario: Number(localStorage.getItem("usuarioId"))
        }
    };

    try {
        const respuesta = await fetch("/api/cuentas", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(cuenta)
        });

        if (!respuesta.ok) {
            throw new Error("No se pudo registrar la cuenta.");
        }

        document.getElementById("mensajeCuenta").textContent =
            "Cuenta registrada correctamente.";

        document.getElementById("formCuenta").reset();

        await cargarCuentas();
        await cargarMovimientos();

    } catch (error) {
        console.error(error);
        document.getElementById("mensajeCuenta").textContent =
            "Error al registrar la cuenta.";
    }
});



// CARGAR CUENTAS EN INGRESOS Y GASTOS

async function cargarCuentasMovimiento() {

    const idUsuario = localStorage.getItem("usuarioId");

    const respuesta = await fetch("/api/cuentas/usuario/" + idUsuario);

    if (!respuesta.ok) {
        throw new Error("No se pudieron cargar las cuentas.");
    }

    const cuentas = await respuesta.json();

    const selector = document.getElementById("cuentaMovimiento");

    selector.innerHTML = '<option value="">Selecciona una cuenta</option>';

    cuentas.forEach(function(cuenta) {

        const opcion = document.createElement("option");

        opcion.value = cuenta.idCuenta;
        opcion.textContent = cuenta.nombre;

        selector.appendChild(opcion);
    });
}



// MOSTRAR CATEGORÍAS


async function cargarCategoriasLista() {

    const lista = document.getElementById("listaCategorias");

    try {
        const respuesta = await fetch("/api/categorias");

        if (!respuesta.ok) {
            throw new Error("No se pudieron consultar las categorías.");
        }

        const categorias = await respuesta.json();

        lista.innerHTML = "";

        categorias.forEach(function(categoria) {

            lista.innerHTML += `
                <div class="cuenta-item">
                    <h3>${categoria.nombre}</h3>
                    <p>Tipo: ${categoria.tipoCategoria}</p>
                </div>
            `;
        });

        if (categorias.length === 0) {
            lista.textContent = "No hay categorías registradas.";
        }

    } catch (error) {
        console.error(error);
        lista.textContent = "Error al cargar las categorías.";
    }
}


 // REGISTRAR UNA CATEGORÍA

document.getElementById("formCategoria").addEventListener("submit", async function(event) {

    event.preventDefault();

    const categoria = {
        nombre: document.getElementById("nombreCategoria").value,
        tipoCategoria: document.getElementById("tipoCategoria").value,
        descripcion: document.getElementById("descripcionCategoria").value,
        estado: true,
        usuario: {
            idUsuario: Number(localStorage.getItem("usuarioId"))
        }
    };

    try {

        const respuesta = await fetch("/api/categorias", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(categoria)
        });

        if (!respuesta.ok) {
            throw new Error(await respuesta.text());
        }

        document.getElementById("mensajeCategoria").textContent =
            "Categoría registrada correctamente.";

        document.getElementById("formCategoria").reset();

        await cargarCategoriasLista();

    } catch (error) {

        console.error("Error al registrar categoría:", error);

        document.getElementById("mensajeCategoria").textContent =
            "No se pudo registrar la categoría.";

    }

});



// CARGAR CATEGORÍAS SEGÚN EL MOVIMIENTO

async function cargarCategorias() {

    const tipo = document.getElementById("tipoMovimiento").value;

    const selector = document.getElementById("categoriaMovimiento");

    selector.innerHTML = '<option value="">Selecciona una categoría</option>';

    if (!tipo) {
        return;
    }

    try {
        const respuesta = await fetch("/api/categorias");

        if (!respuesta.ok) {
            throw new Error("No se pudieron consultar las categorías.");
        }

        const categorias = await respuesta.json();

        categorias.forEach(function(categoria) {

            if (categoria.tipoCategoria === tipo) {

                selector.innerHTML += `
                    <option value="${categoria.idCategoria}">
                        ${categoria.nombre}
                    </option>
                `;
            }
        });

    } catch (error) {
        console.error(error);
    }
}


// Actualizar categorías cuando se elige ingreso o gasto
document.getElementById("tipoMovimiento").addEventListener("change", cargarCategorias);



// PREPARAR EL FORMULARIO DE MOVIMIENTOS


async function prepararMovimientos() {

    try {
        await cargarCuentasMovimiento();

        document.getElementById("categoriaMovimiento").innerHTML =
            '<option value="">Selecciona una categoría</option>';

        document.getElementById("mensajeMovimiento").textContent = "";

    } catch (error) {
        console.error(error);

        document.getElementById("mensajeMovimiento").textContent =
            "No fue posible cargar las cuentas.";
    }
}



// REGISTRAR INGRESOS Y GASTOS

document.getElementById("formMovimiento").addEventListener("submit", async function(event) {
    event.preventDefault();

    const movimiento = {
        tipoTransaccion: document.getElementById("tipoMovimiento").value,
        monto: Number(document.getElementById("montoMovimiento").value),
        fecha: document.getElementById("fechaMovimiento").value,
        descripcion: document.getElementById("descripcionMovimiento").value,
        estado: true,

        cuenta: {
            idCuenta: Number(document.getElementById("cuentaMovimiento").value)
        },

        categoria: {
            idCategoria: Number(document.getElementById("categoriaMovimiento").value)
        }
    };

    try {
        const respuesta = await fetch("/api/transacciones", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(movimiento)
        });

        if (!respuesta.ok) {
            throw new Error(await respuesta.text());
        }

        document.getElementById("mensajeMovimiento").textContent =
            "Movimiento registrado correctamente.";

        document.getElementById("formMovimiento").reset();

        document.getElementById("categoriaMovimiento").innerHTML =
            '<option value="">Selecciona una categoría</option>';

        await cargarCuentas();
        await cargarResumenIngresosGastos();
        await cargarMovimientos();

    } catch (error) {
        console.error("Error al registrar movimiento:", error);

        document.getElementById("mensajeMovimiento").textContent =
            "No se pudo registrar el movimiento: " + error.message;
    }
});


// CONSULTAR Y CALCULAR INGRESOS Y GASTOS



// CONSULTAR Y MOSTRAR MOVIMIENTOS


async function cargarMovimientos() {

    const idUsuario = localStorage.getItem("usuarioId");

    if (!idUsuario) {
        return;
    }

    try {

        // Consultar las cuentas del usuario
        const respuestaCuentas = await fetch(
            "/api/cuentas/usuario/" + idUsuario
        );

        if (!respuestaCuentas.ok) {
            throw new Error("No se pudieron consultar las cuentas.");
        }

        const cuentas = await respuestaCuentas.json();

        let todosLosMovimientos = [];

        // Consultar movimientos de cada cuenta
        for (const cuenta of cuentas) {

            const respuesta = await fetch(
                "/api/transacciones/cuenta/" + cuenta.idCuenta
            );

            if (!respuesta.ok) {
                throw new Error("No se pudieron consultar los movimientos.");
            }

            const movimientos = await respuesta.json();

            // Agregar movimientos a la lista general
            movimientos.forEach(function(movimiento) {
                todosLosMovimientos.push(movimiento);
            });
        }

        // Ordenar del más reciente al más antiguo
        todosLosMovimientos.sort(function(a, b) {
            return new Date(b.fecha) - new Date(a.fecha);
        });

        // Mostrar todos los movimientos
        mostrarListaMovimientos(
            todosLosMovimientos,
            "listaMovimientos"
        );

        // Seleccionar los últimos cinco
        const ultimosMovimientos = todosLosMovimientos.slice(0, 5);

        // Mostrar últimos movimientos en Inicio
        mostrarListaMovimientos(
            ultimosMovimientos,
            "listaUltimosMovimientos"
        );

    } catch (error) {

        console.error("Error al cargar movimientos:", error);

    }
}


// MOSTRAR MOVIMIENTOS EN PANTALLA


function mostrarListaMovimientos(movimientos, elementoId) {

    const lista = document.getElementById(elementoId);

    if (!lista) {
        console.error("No se encontró el elemento:", elementoId);
        return;
    }

    lista.innerHTML = "";

    if (movimientos.length === 0) {
        lista.textContent = "Todavía no hay movimientos registrados.";
        return;
    }

    movimientos.forEach(function(movimiento) {

        const tarjeta = document.createElement("div");
        tarjeta.className = "cuenta-item";

        const titulo = document.createElement("h3");
        titulo.textContent = movimiento.tipoTransaccion;

        const monto = document.createElement("p");
        monto.textContent = "Monto: $" +
            Number(movimiento.monto).toLocaleString("es-CO");

        const categoria = document.createElement("p");
        categoria.textContent = "Categoría: " +
            (movimiento.categoria?.nombre || "Sin categoría");

        const cuenta = document.createElement("p");
        cuenta.textContent = "Cuenta: " +
            (movimiento.cuenta?.nombre || "Sin cuenta");

        const fecha = document.createElement("p");
        fecha.textContent = "Fecha: " + movimiento.fecha;

        const descripcion = document.createElement("p");
        descripcion.textContent = "Descripción: " +
            (movimiento.descripcion || "Sin descripción");

        // BOTÓN PARA ELIMINAR
        const botonEliminar = document.createElement("button");
        botonEliminar.textContent = "Eliminar";
        botonEliminar.className = "btn-eliminar";

        botonEliminar.addEventListener("click", function() {
            eliminarMovimiento(movimiento.idTransaccion);
        });

        tarjeta.append(
            titulo,
            monto,
            categoria,
            cuenta,
            fecha,
            descripcion,
            botonEliminar
        );

        lista.appendChild(tarjeta);

    });
}


// ELIMINAR UNA TRANSACCIÓN

async function eliminarMovimiento(id) {

    const confirmar = confirm(
        "¿Estás seguro de que deseas eliminar este movimiento?"
    );

    if (!confirmar) {
        return;
    }

    try {

        const respuesta = await fetch(
            "/api/transacciones/" + id,
            {
                method: "DELETE"
            }
        );

        if (!respuesta.ok) {
            throw new Error("No se pudo eliminar el movimiento.");
        }

        alert("Movimiento eliminado correctamente.");

        // Actualizar toda la información
        await cargarCuentas();
        await cargarResumenIngresosGastos();
        await cargarMovimientos();

    } catch (error) {

        console.error("Error al eliminar movimiento:", error);

        alert("Ocurrió un error al eliminar el movimiento.");

    }
}



// ACTUALIZAR TARJETAS DE INGRESOS Y GASTOS

async function cargarResumenIngresosGastos() {

    const idUsuario = localStorage.getItem("usuarioId");

    if (!idUsuario) {
        return;
    }

    try {

        // Consultar las cuentas del usuario
        const respuestaCuentas = await fetch(
            "/api/cuentas/usuario/" + idUsuario
        );

        if (!respuestaCuentas.ok) {
            throw new Error("No se pudieron consultar las cuentas.");
        }

        const cuentas = await respuestaCuentas.json();

        let totalIngresos = 0;
        let totalGastos = 0;

        // Consultar los movimientos de cada cuenta
        for (const cuenta of cuentas) {

            const respuestaMovimientos = await fetch(
                "/api/transacciones/cuenta/" + cuenta.idCuenta
            );

            if (!respuestaMovimientos.ok) {
                throw new Error("No se pudieron consultar los movimientos.");
            }

            const movimientos = await respuestaMovimientos.json();

            movimientos.forEach(function(movimiento) {

                if (movimiento.tipoTransaccion === "INGRESO") {
                    totalIngresos += Number(movimiento.monto);
                }

                if (movimiento.tipoTransaccion === "GASTO") {
                    totalGastos += Number(movimiento.monto);
                }

            });
        }

        // Actualizar tarjeta de ingresos
        document.getElementById("totalIngresos").textContent =
            "$" + totalIngresos.toLocaleString("es-CO");

        // Actualizar tarjeta de gastos
        document.getElementById("totalGastos").textContent =
            "$" + totalGastos.toLocaleString("es-CO");

    } catch (error) {
        console.error("Error al actualizar el resumen:", error);
    }
}