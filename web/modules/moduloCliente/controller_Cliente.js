
let clientes = [];
export let f = 0;
let flag = 0;

export async function imprimirTablaCl() {

    fetch('http://localhost:8080/Mexicode_Proyecto/api/cliente/getAll')
            .then(response => {
                if (!response.ok) {
                    throw new Error('Network response was not ok');
                }
                return response.json(); // Asegúrate de que estás convirtiendo el cuerpo a JSON
            })
            .then(data => {
                // Aquí puedes ver los datos que has recibido
                // Maneja los datos como necesites
                clientes = data;
                console.log(clientes);

                document.getElementById("tabCl").innerHTML = "";
                let contenido = "";
                let renglon = "";
                f = 0;
                clientes.forEach(cliente => {
                    renglon = "";

                    /*<th>Nombre</th>
                     <th>Apellidos</th>
                     <th>Teléfono</th>
                     <th>Contraseña</th>
                     <th>Nombre de Usuario</th>*/
                    console.log(cliente);
                    renglon += "<tr onClick='moduloCliente.modificarCl(" + f + ");'>";
                    renglon += "<td>" + cliente.idCliente + "</td>";
                    renglon += "<td>" + cliente.persona.nombre + "</td>";
                    renglon += "<td>" + cliente.persona.apellidos + "</td>";
                    renglon += "<td>" + cliente.persona.telefono + "</td>";
                    renglon += "<td>" + cliente.user.contrasenia + "</td>";
                    renglon += "<td>" + cliente.user.nombre + "</td>";
                    //"<td><button type='button' onClick='moduloCliente.eliminarCl(" + f + ");' class='btn btn-outline-secondary botonRojo'>\
                    //Eliminar</button></td>";
                    renglon += "</tr>";

                    renglon += "</tr>";
                    contenido += renglon;
                    f++;
                });
                document.getElementById("tabCl").innerHTML = contenido;
                populateSelector();
            })
            .catch(error => {
                console.error('Error fetching Client data:', error);
            });

}

export function modificarCl(f) {
    // Get the client object from the global 'clientes' array
    const cliente = clientes[f];

    // Populate the form fields with the selected client's data
    document.getElementById("txtIdPer").value = cliente.persona.idPersona || ""; // ID Persona
    document.getElementById("txtNom").value = cliente.persona.nombre || "";       // Nombre
    document.getElementById("txtApe").value = cliente.persona.apellidos || "";   // Apellidos
    document.getElementById("txtTelUsr").value = cliente.persona.telefono || ""; // Teléfono
    document.getElementById("selector").value = cliente.persona.ciudad || "";    // Ciudad

    document.getElementById("txtIdUsr").value = cliente.user.idUsuario || ""; // ID Usuario
    document.getElementById("txtNomUsr").value = cliente.user.nombre || "";   // Nombre de Usuario
    document.getElementById("txtCont").value = cliente.user.contrasenia || ""; // Contraseña

    document.getElementById("txtIdCl").value = cliente.idCliente || "";
    // ID Cliente btnDelete2
    document.getElementById("btnUpdate").classList.remove("disabled");
    document.getElementById("btnAdd").classList.add("disabled");
    document.getElementById("btnDelete2").classList.remove("disabled");
    // Store the row index for reference during updates
    flag = 1;
}


export function modCl() {
    // Exit the function early

    // Build the updated cliente object from form fields
    let cliente = {
        idCliente: document.getElementById("txtIdCl").value,
        persona: {
            idPersona: document.getElementById("txtIdPer").value,
            nombre: document.getElementById("txtNom").value,
            apellidos: document.getElementById("txtApe").value,
            telefono: document.getElementById("txtTelUsr").value,
            idCiudad: document.getElementById("selector").value // Assuming this is the correct field for the city ID
        },
        activo: 1,
        user: {// Fixing the "user" field name as per your working JSON example
            idUsuario: document.getElementById("txtIdUsr").value,
            nombre: document.getElementById("txtNomUsr").value,
            contrasenia: document.getElementById("txtCont").value,
            activo: 1
        }
    };
    console.log(cliente);

    // Convert the object to a URL-encoded format
    const params = new URLSearchParams();
    params.append('datosCliente', JSON.stringify(cliente));

    // Use the update API to send the modified data
    fetch("http://localhost:8080/Mexicode_Proyecto/api/cliente/update", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: params.toString()
    })
            .then(response => response.json())
            .then(data => {
                if (data.error) {
                    alert("Hubo un error al actualizar");
                    console.log("Error:" + data.error);

                } else {
                    // Reset the form and update the table
                    cancelarCl();
                    imprimirTablaCl();

                }
            })
            .catch(error => {
                alert("Hubo un error al actualizar");
                console.log("Error:" + error);
            });
}


export function cancelarCl() {
    // Clear all input fields in the form
    document.getElementById("txtIdPer").value = "";      // ID Persona
    document.getElementById("txtNom").value = "";        // Nombre
    document.getElementById("txtApe").value = "";        // Apellidos
    document.getElementById("txtTelUsr").value = "";     // Teléfono
    document.getElementById("selector").value = "";      // Ciudad

    document.getElementById("txtIdUsr").value = "";      // ID Usuario
    document.getElementById("txtNomUsr").value = "";     // Nombre de Usuario
    document.getElementById("txtCont").value = "";       // Contraseña

    document.getElementById("txtIdCl").value = "";       // ID Cliente
    flag = 0;
    document.getElementById("btnUpdate").classList.add("disabled");
    document.getElementById("btnAdd").classList.remove("disabled");
    document.getElementById("btnDelete2").classList.add("disabled");
}


export function insertCliente() {
    // Gather values from the text fields
    let cliente = {
        idCliente: 0,
        persona: {
            idPersona: 0,
            nombre: document.getElementById("txtNom").value,
            apellidos: document.getElementById("txtApe").value,
            telefono: document.getElementById("txtTelUsr").value,
            idCiudad: document.getElementById("selector").value // Assuming this is the correct field for the city ID
        },
        activo: 1,
        user: {// Fixing the "user" field name as per your working JSON example
            idUsuario: 0,
            nombre: document.getElementById("txtNomUsr").value,
            contrasenia: document.getElementById("txtCont").value,
            activo: 1
        }
    };

    // Convert the object to a URL-encoded format
    const params = new URLSearchParams();
    params.append('datosCliente', JSON.stringify(cliente));

    // Send a POST request to the API
    fetch("http://localhost:8080/Mexicode_Proyecto/api/cliente/insert", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded" // Correct header for URL-encoded data
        },
        body: params.toString() // Send the URL-encoded body
    })
            .then(response => response.json())
            .then(data => {
                if (data.error) {
                    console.error("Error:", data.error);
                    alert("An error occurred while inserting the cliente.");
                } else {
                    console.log(data);
                    imprimirTablaCl();
                    cancelarCl();
                }

            })
            .catch(error => {
                console.error("Error:", error);
                alert("An error occurred while inserting the cliente.");

            });
}


export async function eliminarCl() {
    const id = document.getElementById("txtIdCl").value;
    console.log(id);
    const cliente = clientes.find(cl => cl.idCliente == id);
    if (!cliente) {
        alert("Cliente no encontrado.");
        return;
    }
    console.log(cliente);
   
    fetch("http://localhost:8080/Mexicode_Proyecto/api/cliente/delete", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: `datosCliente=${encodeURIComponent(JSON.stringify(cliente))}`
    })
            .then(response => response.json())
            .then(data => {
                if (data.error) {
                    
                } else {
                    
                    imprimirTablaCl();  // Refresh the table
                    cancelarCl();
                }
            })
            .catch(error => {
                console.error('Error deleting client:', error);
                    alert("Error al eliminar");
                    console.log("error:"+error);
            });

}

export function populateSelector() {
    // Fetch the list of cities from the API
    fetch('http://localhost:8080/Mexicode_Proyecto/api/cliente/getAllCiudades')
            .then(response => {
                if (!response.ok) {
                    throw new Error('Network response was not ok');
                }
                return response.json(); // Parse the JSON data from the API response
            })
            .then(data => {
                // Get the 'selector' element (the dropdown)
                const selector = document.getElementById("selector");

                // Clear existing options
                selector.innerHTML = '';

                // Add an empty option as the first choice
                const defaultOption = document.createElement('option');
                defaultOption.textContent = 'Seleccione una ciudad';
                defaultOption.value = '';
                selector.appendChild(defaultOption);

                // Iterate over the cities and add them to the dropdown
                data.forEach(city => {
                    const option = document.createElement('option');
                    option.value = city.idCiudad;      // Set the city ID as the value
                    option.textContent = city.nombre;  // Set the city name as the display text
                    selector.appendChild(option);      // Add the option to the dropdown
                });
            })
            .catch(error => {
                console.error('Error fetching city data:', error);
            });
}


export function buscarCl() {
    let buscar = document.getElementById("txtBusCl").value;

    // If the search term is '*' show all clients again
    if (buscar === '*') {
        imprimirTablaCl();
        return; // Exit the function early to avoid further processing
    }

    let textoTabla = "";
    let clienteEncontrado = false;

    // Loop through the global clientes array to find matching records
    for (let i = 0; i < clientes.length; i++) {
        let cliente = clientes[i];
        if (
                cliente.persona.nombre.includes(buscar) ||
                cliente.persona.apellidos.includes(buscar) ||
                cliente.persona.telefono.includes(buscar) ||
                cliente.user.nombre.includes(buscar) ||
                cliente.user.contrasenia.includes(buscar)
                ) {
            clienteEncontrado = true;
            textoTabla += "<tr onClick='moduloCliente.modificarCl(" + f + ");'>";
            textoTabla += "<td>" + cliente.idCliente + "</td>";
            textoTabla += "<td>" + cliente.persona.nombre + "</td>";
            textoTabla += "<td>" + cliente.persona.apellidos + "</td>";
            textoTabla += "<td>" + cliente.persona.telefono + "</td>";
            textoTabla += "<td>" + cliente.user.contrasenia + "</td>";
            textoTabla += "<td>" + cliente.user.nombre + "</td>";
            
        }
    }

    // If no clients matched the search term
    if (!clienteEncontrado) {
        textoTabla = "<tr><td colspan='7'>No se encontraron resultados de búsqueda</td></tr>";
    }

    // Update the table with the search results
    document.getElementById("tabCl").innerHTML = textoTabla;
}





