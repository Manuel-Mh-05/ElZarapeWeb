
let sucursales = [];
export let f2 = 0;
let flag2 = 0;

fetch('modules/moduloSucursal/data_Sucursal.json')
        .then(function (response) {
            return response.json();
        })
        .then(function (jsondata) {
            sucursales = jsondata;
            console.log(sucursales);
            imprimirTablaSu();
        });

export async function imprimirTablaSu() {

    fetch('http://localhost:8080/Mexicode_Proyecto/api/sucursal/getAll')
            .then(response => {
                if (!response.ok) {
                    throw new Error('Network response was not ok');
                }
                return response.json(); // Asegúrate de que estás convirtiendo el cuerpo a JSON
            })
            .then(data => {
                // Aquí puedes ver los datos que has recibido
                // Maneja los datos como necesites
                sucursales = data;
                console.log(sucursales);
                document.getElementById("tblSucursal").innerHTML = "";
                let contenido = "";
                let renglon = "";
                f2 = 0;
                sucursales.forEach(sucursal => {
                    renglon = "";
                    console.log(sucursal);
                    renglon += "<tr onClick='moduloSucursal.modificarSu(" + f2 + ");'>";
                    renglon += "<td>" + sucursal.idSucursal + "</td>";
                    renglon += "<td>" + sucursal.foto + "</td>";
                    renglon += "<td>" + sucursal.nombre + "</td>";
                    renglon += "<td>" + sucursal.calle + "</td>";
                    renglon += "<td>" + sucursal.latitud + "</td>";
                    renglon += "<td>" + sucursal.longitud + "</td>";
                    renglon += "<td>" + sucursal.horarios + "</td>";
                    renglon += "<td>" + sucursal.activo + "</td>";
                    //"<td><button type='button' onClick='modulosucursal.eliminarSu(" + f + ");' class='btn btn-outline-secondary botonRojo'>\
                    //Eliminar</button></td>";
//                    renglon += "</tr>";
                    renglon += "</tr>";
                    contenido += renglon;
                    f2++;
                });
                document.getElementById("tblSucursal").innerHTML = contenido;
                populateSelector();
            })
            .catch(error => {
                console.error('Error fetching Sucursal data:', error);
            });
}

export function modificarSu(f2) {

    let sucursal = sucursales[f2];

    document.getElementById("txtIdSuc").value = sucursal.idSucursal ;
    document.getElementById("txtNom").value = sucursal.nombre ;
    document.getElementById("txtLat").value = sucursal.latitud || "";
    document.getElementById("txtLon").value = sucursal.longitud || "";
    document.getElementById("txtFoto").value = sucursal.foto || "";
    document.getElementById("txtUrlWeb").value = sucursal.urlWeb || "";
    document.getElementById("txtHorarios").value = sucursal.horarios || "";
    document.getElementById("txtCalle").value = sucursal.calle || "";
    document.getElementById("txtNumCalle").value = sucursal.numCalle || "";
    document.getElementById("txtColonia").value = sucursal.colonia || "";
    document.getElementById("selector").value = sucursal.ciudad.idCiudad || "";
    // ID sucursal btnDelete2
    document.getElementById("btnUpdate").classList.remove("disabled");
    document.getElementById("btnAdd").classList.add("disabled");
    document.getElementById("btnDelete2").classList.remove("disabled");

    // Store the row index for reference during updates
    flag2 = 1;
}

export function modSu() {
// Exit the function early

// Build the updated sucursal object from form fields
    let sucursal = {
        idSucursal: document.getElementById("txtIdSuc").value, // ID de la sucursal
        nombre: document.getElementById("txtNom").value, // Nombre de la sucursal
        latitud: document.getElementById("txtLat").value, // Latitud
        longitud: document.getElementById("txtLon").value, // Longitud
        foto: document.getElementById("txtFoto").value || '', // Foto en formato base64 o URL
        urlWeb: document.getElementById("txtUrlWeb").value || '', // URL web de la sucursal
        horarios: document.getElementById("txtHorarios").value || '', // Horarios de la sucursal
        calle: document.getElementById("txtCalle").value, // Calle
        numCalle: document.getElementById("txtNumCalle").value, // Número de calle
        colonia: document.getElementById("txtColonia").value, // Colonia
        ciudad: {
            idCiudad: document.getElementById("selector").value
        },
        activo: 1 // Indicador de actividad
    };

    console.log(sucursal);

    // Convert the object to a URL-encoded format
    const params = new URLSearchParams();
    params.append('sucursal', JSON.stringify(sucursal));
    // Use the update API to send the modified data
    fetch('http://localhost:8080/Mexicode_Proyecto/api/sucursal/modificar', {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: params.toString()
    })
            .then(response => response.json())
            .then(data => {
                if (data.error) {
                        console.log("Sucursal completa: "+JSON.stringify(sucursal));

                    alert("Hubo un error al actualizar");
                    console.log("Error:" + data.error);
                    console.log(sucursal);
//                    console.log(response)
                } else {
                    // Reset the form and update the table
                    cancelarSu();
                    imprimirTablaSu();
                }
            })
            .catch(error => {
                alert("Hubo un error al actualizar");
                console.log("Error:" + error);
            });
}

export function cancelarSu() {
    // Clear all input fields related to the sucursal
    document.getElementById("txtIdSuc").value = ""; // ID Sucursal
    document.getElementById("txtNom").value = ""; // Nombre de la sucursal
    document.getElementById("txtLat").value = ""; // Latitud
    document.getElementById("txtLon").value = ""; // Longitud
    document.getElementById("txtFoto").value = ""; // Foto
    document.getElementById("txtUrlWeb").value = ""; // URL web
    document.getElementById("txtHorarios").value = ""; // Horarios
    document.getElementById("txtCalle").value = ""; // Calle
    document.getElementById("txtNumCalle").value = ""; // Número de calle
    document.getElementById("txtColonia").value = ""; // Colonia
    document.getElementById("selector").value = ""; // Ciudad

    // Reset control flags and button states
    flag2 = 0;
    document.getElementById("btnUpdate").classList.add("disabled");
    document.getElementById("btnAdd").classList.remove("disabled");
    document.getElementById("btnDelete2").classList.add("disabled");
}

export function insertSucursal() {
    // Gather values from the text fields for sucursal
    let datosSucursal ={
        //idSucursal: document.getElementById("txtIdSuc").value, // ID de la sucursal
        nombre: document.getElementById("txtNom").value, // Nombre de la sucursal
        latitud: document.getElementById("txtLat").value, // Latitud
        longitud: document.getElementById("txtLon").value, // Longitud
        foto: document.getElementById("txtFoto").value || '', // Foto en formato base64 o URL
        urlWeb: document.getElementById("txtUrlWeb").value || '', // URL web de la sucursal
        horarios: document.getElementById("txtHorarios").value || '', // Horarios de la sucursal
        calle: document.getElementById("txtCalle").value, // Calle
        numCalle: document.getElementById("txtNumCalle").value, // Número de calle
        colonia: document.getElementById("txtColonia").value, // Colonia
        ciudad: { 
            idCiudad: document.getElementById("selector").value
        },
        activo: 1 // Indicador de actividad
    };

//    alert(datosSucursal);
    console.log("Sucursal JSON:", JSON.stringify(datosSucursal));

    // Convert the object to a URL-encoded format
    const params = new URLSearchParams();
    params.append('datosSucursal', JSON.stringify(datosSucursal)); // Asegúrate de que el nombre del parámetro coincida con el esperado

    // Send a POST request to the API
    fetch('http://localhost:8080/Mexicode_Proyecto/api/sucursal/insertar', {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: params.toString()
    })
    .then(response => {
        if (!response.ok) {
            throw new Error(`HTTP error! Status: ${response.status}`);
        }
        return response.json();
    })
    .then(data => {
        if (data.error) {
            console.error("Error:", data.error);
            alert("An error occurred while inserting the sucursal.");
            console.log("Response data: " + JSON.stringify(data));
        } else {
            console.log("Response Data:", data);
            imprimirTablaSu();
            cancelarSu();
            console.log("Sucursal JSON:", JSON.stringify(datosSucursal));
        }
    });
}

export async function eliminarSu() {
    const id = document.getElementById("txtIdSuc").value;
    console.log(id);
    const sucursal = sucursales.find(su => su.idSucursal === parseInt(id, 10));
    if (!sucursal) {
        alert("sucursal no encontrada.");
        return;
    }
    console.log(sucursal);
    fetch('http://localhost:8080/Mexicode_Proyecto/api/sucursal/eliminar', {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: `idSucursal=${encodeURIComponent(id)}`
    })
    .then(response => response.json())
    .then(data => {
        if (data.error) {
            alert(`Error: ${data.error}`);
        } else {
            alert(data.message);
            imprimirTablaSu(); // Refresh the table
            cancelarSu(); // Clear the form or reset the state
        }
    })
    .catch(error => {
        console.error('Error deleting sucursal:', error);
        alert("Error al eliminar");
    });
}

export function populateSelector() {
// Fetch the list of cities from the API
    fetch('http://localhost:8080/Mexicode_Proyecto/api/sucursal/getAllCiudades')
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
                    option.value = city.idCiudad; // Set the city ID as the value
                    option.textContent = city.nombre; // Set the city name as the display text
                    selector.appendChild(option); // Add the option to the dropdown
                });
            })
            .catch(error => {
                console.error('Error fetching city data:', error);
            });
}

export function buscarSu() {
    let buscar = document.getElementById("txtBusquedaSucursal").value;

    // If the search term is '*' show all sucursales again
    if (buscar === '*') {
        imprimirTablaSu();
        return; // Exit the function early to avoid further processing
    }

    let textoTabla = "";
    let sucursalEncontrado = false;

    // Loop through the global sucursales array to find matching records
    for (let i = 0; i < sucursales.length; i++) {
        let sucursal = sucursales[i];

        if (
                sucursal.nombre.includes(buscar) ||
                sucursal.latitud.includes(buscar) ||
                sucursal.longitud.includes(buscar) ||
                sucursal.calle.includes(buscar) ||
                sucursal.numCalle.includes(buscar) ||
                sucursal.colonia.includes(buscar) ||
                (sucursal.idCiudad && sucursal.idCiudad.toString().includes(buscar)) // Ensure idCiudad is defined before converting to string
                ) {
            sucursalEncontrado = true;
            textoTabla += "<tr onClick='modulosucursal.modificarSu(" + sucursal.idSucursal + ");'>";
            textoTabla += "<td>" + sucursal.idSucursal + "</td>";
            textoTabla += "<td>" + sucursal.nombre + "</td>";
            textoTabla += "<td>" + sucursal.latitud + "</td>";
            textoTabla += "<td>" + sucursal.longitud + "</td>";
            textoTabla += "<td>" + sucursal.calle + "</td>";
            textoTabla += "<td>" + sucursal.numCalle + "</td>";
            textoTabla += "<td>" + sucursal.colonia + "</td>";
            textoTabla += "<td>" + sucursal.idCiudad + "</td>";
            textoTabla += "</tr>"; // Close the table row tag
        }
    }

    // If no sucursal matched the search term
    if (!sucursalEncontrado) {
        textoTabla = "<tr><td colspan='8'>No se encontraron resultados de búsqueda</td></tr>";
    }

    // Update the table with the search results
    document.getElementById("tblSucursal").innerHTML = textoTabla;
}





