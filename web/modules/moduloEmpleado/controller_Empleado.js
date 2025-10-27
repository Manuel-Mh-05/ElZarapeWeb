let empleados = [];  // Variable global para almacenar los usuarios
let indexEmpleadoSeleccionado = null;  
let empleadoPId = null;

// Llama a la función para obtener los usuarios y actualizar la tabla
document.addEventListener("DOMContentLoaded", function () {
    
    obtenerEmpleados(); // Ejecuta la función para obtener y mostrar usuarios cuando la página esté cargada
});
document.querySelectorAll('.btn-eliminar').forEach((button) => {
    button.addEventListener('click', (event) => {
        empleadoPId = event.target.getAttribute('data-id'); // Obtener ID del usuario
        if (confirm(`¿Estás seguro de que deseas eliminar al empleado con ID ${empleadoPId}?`)) {
            deleteEmpleado(); // Llamar a la función para eliminar
        }
    });
});


function obtenerEmpleados() {
    console.log("Ejecutando obtener Empleados...");

    const url = "http://localhost:8080/Mexicode_Proyecto/api/empleado/getAll";

    fetch(url)
        .then(response => {
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            return response.json(); // Convierte la respuesta a JSON
        })
        .then(data => {
            console.log("Empleados obtenidos:", data); // Muestra los datos en consola
            empleados = data; // Almacena los empleados en la variable global
            actualizarTablaEmpleados(data); // Llama a la función para actualizar la tabla
        })
        .catch(error => {
            console.error("Error al obtener los empleados:", error);
        });
}


function actualizarTablaEmpleados(empleados) {
    const tablaBody = document.querySelector("#tblEmpleado"); // Asegúrate de que el id sea correcto
    if (!tablaBody) {
        console.error("No se encontró el elemento tbody con el ID #tblEmpleado.");
        return;
    }

    tablaBody.innerHTML = ""; // Limpia cualquier contenido previo de la tabla

    // Iterar sobre los empleados y generar una fila para cada uno
    empleados.forEach((empleado, index) => {
        console.log(`Índice: ${index} - Empleado: ${empleado.nombre}`);
        console.log("Generando fila para usuario:", empleado);
        const fila = `
              <tr class="empleado-row" data-id="${empleado.idEmpleado}">
                <td>${empleado.idEmpleado || "N/A"}</td>
                <td>${empleado.persona?.nombrePersona || "Sin nombre"}</td>
                <td>${empleado.persona?.apellidos || "Sin apellido"}</td>
                <td>${empleado.persona?.telefono || "Sin teléfono"}</td>
                <td>${empleado.persona?.idCiudad || "Sin ciudad"}</td>
                <td>${empleado.idSucursal || "Sin sucursal"}</td>
                <td>${empleado.usuario?.nombre || "Sin usuario"}</td>
                <td>${empleado.usuario?.contrasenia || "Sin contraseña"}</td>
                <td>${empleado.activo === 1 ? "Activo" : "Inactivo"}</td>
            </tr>   
        `;
        tablaBody.innerHTML += fila;
    });

    // Agregar el event listener para seleccionar un empleado al hacer clic en la fila
    document.querySelectorAll(".empleado-row").forEach(fila => {
        fila.addEventListener("click", function () {
            empleadoPId = this.getAttribute("data-id"); // Asigna el ID del empleado seleccionado
            seleccionarEmpleado(empleadoPId); // Llama a la función de selección
        });
    });
}
// Llama a la función para probar
obtenerEmpleados();

function seleccionarEmpleado(id) {
    const empleado = empleados.find(u => u.idEmpleado == id);

    if (!empleado) {
        console.error("Empleado no encontrado.");
        return;
    }

    // Habilitar los botones de "Actualizar" y "Eliminar"
    document.getElementById("btnUpdate").classList.remove("disabled");
    document.getElementById("btnDelete2").classList.remove("disabled");

    // Deshabilitar el botón "Registrar"
    document.getElementById("btnAdd").classList.add("disabled");
    
    // Llenar el formulario con los datos del empleado seleccionado
    document.getElementById("txtIdEmpleado").value = empleado.idEmpleado || "N/A";
    document.getElementById("txtNombre").value = empleado.persona?.nombrePersona || "Sin nombre";
    document.getElementById("txtApellido").value = empleado.persona?.apellidos || "Sin apellido";
    document.getElementById("txtTelefono").value = empleado.persona?.telefono || "Sin teléfono";
    document.getElementById("txtCiudad").value = empleado.persona?.idCiudad || "Sin ciudad";  // Asegúrate de que el campo idCiudad se maneje correctamente
    document.getElementById("txtSucursal").value = empleado.idSucursal || "Sin sucursal";
    document.getElementById("txtUsuario").value = empleado.usuario?.nombre || "Sin usuario";
    document.getElementById("txtContrasenia").value = empleado.usuario?.contrasenia || "Sin contraseña";
    document.getElementById("txtActivo").value = empleado.activo === 1 ? "Activo" : "Inactivo";  // Si activo es 1, mostrar "Activo", de lo contrario "Inactivo"
}



     // Asignamos el índice seleccionado



export function clean() {
   document.getElementById("txtIdEmpleado").value = "";
document.getElementById("txtNombre").value = "";
document.getElementById("txtApellido").value = "";
document.getElementById("txtTelefono").value = "";
document.getElementById("txtCiudad").value = "";
document.getElementById("txtSucursal").value = "";
document.getElementById("txtUsuario").value = "";
document.getElementById("txtContrasenia").value = "";
document.getElementById("txtActivo").value = "";


     // Deshabilitar los botones de "Actualizar" y "Eliminar"
    document.getElementById("btnUpdate").classList.add("disabled");
    document.getElementById("btnDelete2").classList.add("disabled");

    // Habilitar el botón "Registrar"
    document.getElementById("btnAdd").classList.remove("disabled");
    empleadoPId = null; 
}

document.querySelectorAll('.btn-eliminar').forEach((button) => {
    button.addEventListener('click', (event) => {
        empleadoPId = event.target.getAttribute('data-id'); // Obtener ID del usuario
        if (confirm(`¿Estás seguro de que deseas eliminar al empleado con ID ${empleadoPId}?`)) {
            deleteEmpleado(); // Llamar a la función para eliminar
        }
    });
});



export function deleteEmpleado() {
    if (empleadoPId === null) { // Verifica que exista un empleado seleccionado
        console.error("No se ha seleccionado ningún empleado para eliminar");
        return;
    }

    // Crear los datos a enviar
    const data = { estatus: '0', idEmpleado: empleadoPId };
    console.log(JSON.stringify(data)); // Verificar los datos enviados al backend

    // Formatear los datos como URLSearchParams
    const datos_servicio = { datosEmpleado: JSON.stringify(data) };
    const parametro = new URLSearchParams(datos_servicio);

    // Configurar la solicitud
    const options = {
        method: 'POST', // Envío POST para actualizar el estatus del empleado
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded;charset=UTF-8',
        },
        body: parametro, // Cuerpo de la solicitud con parámetros codificados
    };

    // Enviar la solicitud al backend
    fetch('/Mexicode_Proyecto/api/empleado/delete', options)
        .then((response) => response.json())
        .then((response2) => {
            console.log(response2); // Confirmar la respuesta del servidor
            obtenerEmpleados(); // Llamar a la función para actualizar la tabla
            clean(); // Limpiar el formulario o variables
        })
        .catch((error) => console.error('Error:', error));
}

export function updateEmpleado() {
    // Obtener valores del formulario
    let idEmpleado = document.getElementById("txtIdEmpleado").value;
    let nombrePersona = document.getElementById("txtNombre").value;
    let apellidos = document.getElementById("txtApellido").value;
    let telefono = document.getElementById("txtTelefono").value;
    let idCiudad = document.getElementById("txtCiudad").value;
    let idSucursal = document.getElementById("txtSucursal").value;
    let nombreUsuario = document.getElementById("txtUsuario").value;
    let contrasenia = document.getElementById("txtContrasenia").value;
    let activo = document.getElementById("txtActivo").value === "Activo" ? 1 : 0;

    // Validar campos antes de enviar
    if (!idEmpleado || !nombrePersona || !apellidos || !telefono || !idCiudad || !idSucursal || !nombreUsuario || !contrasenia) {
        console.error("Todos los campos son obligatorios.");
        return;
    }

    // Crear objeto del empleado con los datos del formulario
    const empleado = {
        idEmpleado: idEmpleado,
        persona: {
            nombrePersona: nombrePersona,
            apellidos: apellidos,
            telefono: telefono,
            idCiudad: idCiudad
        },
        idSucursal: idSucursal,
        usuario: {
            nombre: nombreUsuario,
            contrasenia: contrasenia
        },
        activo: activo
    };

    console.log("Datos a actualizar:", JSON.stringify(empleado));

    // Configurar la solicitud
    const options = {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json' // Enviar como JSON
        },
        body: JSON.stringify(empleado) // Convertir el objeto a JSON
    };

    // Enviar solicitud al backend
    fetch('/Mexicode_Proyecto/api/empleado/update', options)
        .then(response => response.json()) // Esperar la respuesta en JSON
        .then(responseData => {
            console.log("Respuesta del servidor:", responseData);

            // Recargar tabla de empleados
            obtenerEmpleados();

            // Limpiar el formulario
            clean();
        })
        .catch(error => {
            console.error("Error al actualizar el empleado:", error);
        });
}
document.getElementById("btnAdd").addEventListener("click", addEmpleado);

export function addEmpleado() {
    const empleado = {
        persona: {
            nombrePersona: document.getElementById("txtNombre").value,
            apellidos: document.getElementById("txtApellido").value,
            telefono: document.getElementById("txtTelefono").value
        },
        idSucursal: document.getElementById("txtSucursal").value,
        usuario: {
            nombreUsuario: document.getElementById("txtUsuario").value,
            contrasenia: document.getElementById("txtContrasenia").value
        },
        activo: document.getElementById("txtActivo").value === "Activo" ? 1 : 0
    };

    fetch('/Mexicode_Proyecto/api/empleado/insert', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(empleado)
    })
    .then(response => {
        if (!response.ok) {
            throw new Error('Error al agregar empleado');
        }
        return response.json();
    })
    .then(data => {
        console.log('Empleado agregado con ID:', data.idEmpleado);
        // Recarga la tabla de empleados o realiza otras acciones
        obtenerEmpleados();
        clean();
    })
    .catch(error => console.error('Error al agregar empleado:', error));
}

document.getElementById("txtBusquedaEmpleado").addEventListener("input", searchEmpleado);
export function searchEmpleado() {
    // Obtiene el valor ingresado en el campo de búsqueda y lo convierte a minúsculas
    let filtro = document.getElementById("txtBusquedaEmpleado").value.toLowerCase();
    let filtroPor = document.getElementById("filtroPorEmpleado").value; // Filtro seleccionado por el usuario

    let resultados = [];
    
    // Aplica el filtro según el campo seleccionado
    if (filtroPor === "idEmpleado") {
        resultados = empleados.filter(empleado => empleado.idEmpleado.toString().toLowerCase().includes(filtro));
    } else if (filtroPor === "nombre") {
        resultados = empleados.filter(empleado => empleado.persona.nombrePersona.toLowerCase().includes(filtro));
    } else if (filtroPor === "apellido") {
        resultados = empleados.filter(empleado => empleado.persona.apellidos.toLowerCase().includes(filtro));
    } else if (filtroPor === "telefono") {
        resultados = empleados.filter(empleado => empleado.persona.telefono.includes(filtro));
    } else if (filtroPor === "ciudad") {
        resultados = empleados.filter(empleado => empleado.persona.ciudad.toLowerCase().includes(filtro));
    } else if (filtroPor === "sucursal") {
        resultados = empleados.filter(empleado => empleado.sucursal.nombreSucursal.toLowerCase().includes(filtro));
    } else if (filtroPor === "usuario") {
        resultados = empleados.filter(empleado => empleado.usuario.nombreUsuario.toLowerCase().includes(filtro));
    } else if (filtroPor === "activo") {
        resultados = empleados.filter(empleado => empleado.activo.toString().includes(filtro));
    } else {
        resultados = empleados; // Si no hay filtro seleccionado, muestra todos los empleados
    }

    // Construye el cuerpo de la tabla con los resultados filtrados
    let cuerpo = "";
    resultados.forEach(function (empleado) {
        let registro = `
            <tr onclick="seleccionarEmpleado(${empleado.idEmpleado});">
                <td>${empleado.idEmpleado}</td>
                <td>${empleado.persona.nombrePersona}</td>
                <td>${empleado.persona.apellidos}</td>
                <td>${empleado.persona.telefono}</td>
                <td>${empleado.persona.ciudad}</td>
                <td>${empleado.sucursal.nombreSucursal}</td>
                <td>${empleado.usuario.nombreUsuario}</td>
                <td>${empleado.usuario.contrasenia}</td>
                <td>${empleado.activo === 1 ? "Activo" : "Inactivo"}</td>
            </tr>
        `;
        cuerpo += registro;
    });

    // Muestra los resultados en la tabla de empleados
    document.getElementById("tblEmpleado").innerHTML = cuerpo;

    // Si no hay resultados, muestra un mensaje en la tabla
    if (resultados.length === 0) {
        document.getElementById("tblEmpleado").innerHTML = `
            <tr>
                <td colspan="9">No se encontraron empleados con ese criterio de búsqueda</td>
            </tr>
        `;
    }
}




