let categorias =[];


export function CargarTablaCat() {
    let ruta = "http://localhost:8080/Mexicode_Proyecto/api/categoria/getAll";
    fetch(ruta)
            .then(function (response) {
                return response.json();
            }).then(function (data) {
                categorias= data;
        console.log(data); // Check the data being received
        const tablaRegistros = document.getElementById("tblCategoria").getElementsByTagName('tbody')[0];
        tablaRegistros.innerHTML = "";
        data.forEach(function (categoria) {
            const nuevaFila = tablaRegistros.insertRow(-1);
            nuevaFila.insertCell(0).innerHTML = categoria.idCategoria;
            nuevaFila.insertCell(1).innerHTML = categoria.descripcion;
            nuevaFila.insertCell(2).innerHTML = categoria.tipo;
            nuevaFila.insertCell(3).innerHTML = categoria.activo;
            nuevaFila.addEventListener("click", function () {
                document.getElementById("btnUpdate").classList.remove("disabled");
                document.getElementById("btnDelete2").classList.remove("disabled");
                document.getElementById("btnAdd").classList.add("disabled");
                document.getElementById("txtIdCategoria").value = categoria.idCategoria;
                document.getElementById("txtDescripcion").value = categoria.descripcion;
                document.getElementById("txtTipo").value = categoria.tipo;
                document.getElementById("txtEstatus").value = categoria.activo;
            });
        });
    })
            .catch(function (error) {
                console.error("ERROR AL CARGAR LA TABLA:" + error);
            });
}


export function insertar() {
    let ruta = "http://localhost:8080/Mexicode_Proyecto/api/categoria/save";
    try {
        let v_descripcion = document.getElementById("txtDescripcion").value;
        let v_tipo = document.getElementById("txtTipo").value;
        let v_activo = "1";
        let datosCategoria = {
            idCategoria: "0",
            descripcion: v_descripcion,
            tipo: v_tipo,
            activo: v_activo
        };
        console.log(datosCategoria);
        let params = new URLSearchParams();
        params.append("datosCategoria", JSON.stringify(datosCategoria));

        console.log(params.toString());
        const requestOptions = {
            method: 'POST',
            headers: {'Content-Type': 'application/x-www-form-urlencoded'},
            body: params.toString()
        };
        fetch(ruta, requestOptions)
                .then(response => {
                    console.log(response);
                    if (!response.ok) {
                        return response.text().then(text => {
                            throw new Error(text); // Captura el mensaje de error de la respuesta
                        });
                    }
                    return response.json();
                })
                .then(json => {
                    console.log(json);
                    alert("Se ingresó exitosamente a: " + json.descripcion);
                })
                .catch(error => {
                    console.error('Error:', error);
                });
    } catch (e) {
        console.log(e);
    }
    limpiarCategoria();
    CargarTablaCat();

}

export function limpiarCategoria() {
    document.getElementById("txtIdCategoria").value = "";
    document.getElementById("txtDescripcion").value = "";
    document.getElementById("txtTipo").value = "";
    document.getElementById("txtEstatus").value = "";

    document.getElementById("btnUpdate").classList.add("disabled");
    document.getElementById("btnDelete2").classList.add("disabled");
    document.getElementById("btnAdd").classList.remove("disabled");
}


export function actualizarCat() {
    let url = "http://localhost:8080/Mexicode_Proyecto/api/categoria/save";
    let v_idCategoria = document.getElementById("txtIdCategoria").value;
    let v_descripcion = document.getElementById("txtDescripcion").value;
    let v_tipo = document.getElementById("txtTipo").value;
    let v_activo = "1";

    let datosCategoria = {
        idCategoria: v_idCategoria,
        descripcion: v_descripcion,
        tipo: v_tipo,
        activo: v_activo
    };
    console.log(datosCategoria);

    let params = new URLSearchParams();
    params.append("datosCategoria", JSON.stringify(datosCategoria));

    console.log(params.toString());

    const requestOptions = {
        method: 'POST',
        headers: {'Content-Type': 'application/x-www-form-urlencoded'},
        body: params.toString()
    };
    fetch(url, requestOptions)
            .then(response => {
                console.log(response);
                if (!response.ok) {
                    return response.text().then(text => {
                        throw new Error(text); // Captura el mensaje de error de la respuesta
                    });
                }
            })
            .then(json => {
                console.log(json);
                alert("Se actualizó exitosamente!!");
                CargarTablaCat();
            })
            .catch(error => {
                console.error('Error:', error);
            });
    limpiarCategoria();
    CargarTablaCat();
    
}

export function eliminarCat() {
    let v_idCategoria = document.getElementById("txtIdCategoria").value;
    let url = "http://localhost:8080/Mexicode_Proyecto/api/categoria/save";

    let datosCategoria = {
        idCategoria: v_idCategoria,
        activo: 0
    };
    console.log(datosCategoria);
    CargarTablaCat();
    let params = new URLSearchParams();
    params.append("datosCategoria", JSON.stringify(datosCategoria));
    console.log(params.toString());

    const requestOptions = {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        },
        body: params.toString()
    };

    fetch(url, requestOptions)
            .then(response => {
                console.log(response);
                if (!response.ok) {
                    return response.text().then(text => {
                        throw new Error(text);
                    });
                }
                return response.json();
            })
            .then(json => {
                console.log(json);
                alert("Eliminado exitosamente IdCategoria: " + json.idCategoria);
                console.log(datosCategoria);
                CargarTablaCat();
                limpiarCategoria();
            })
            .catch(error => {
                console.error('Error:', error);
            });
            CargarTablaCat();
}

export function imprimir() {
    let contenido = document.getElementById("tblCategoria").outerHTML;
    let ventana = window.open("", "", "width=800,height=600");
    ventana.document.write("<html><head><title>Resultados de búsqueda</title></head><body>");
    ventana.document.write("<h1>Resultados de búsqueda</h1>");
    ventana.document.write("<table border='1' cellpadding='5' cellspacing='0'>");
    ventana.document.write(contenido);
    ventana.document.write("</table>");
    ventana.document.write("</body></html>");
    ventana.document.close(); // Necesario para que el navegador procese el contenido antes de imprimir
    ventana.focus(); // Asegura que la ventana de impresión esté en primer plano
    ventana.print(); // Abre la ventana de impresión del sistema automáticamente
}

export function BuscarCategoria() {
    let filtro = document.getElementById("txtBusquedaCategoria").value.toLowerCase();
    let filtroPor = document.getElementById("filtroPor").value;
    let resultados = categorias.filter(element => 
        element[filtroPor].toString().toLowerCase().includes(filtro)
    );

    let cuerpo = "";
    resultados.forEach(function(categoria) {
        let registro = `
        <tr onclick="moduloCategoria.selectCategoria(${categorias.indexOf(categoria)});">
            <td>${categoria.idCategoria}</td>
            <td>${categoria.descripcion}</td>
            <td>${categoria.tipo}</td>
            <td>${categoria.activo}</td>
        </tr>`;
        cuerpo += registro;
    });
    console.log(cuerpo);
    document.getElementById("tblCategoria").getElementsByTagName('tbody')[0].innerHTML = cuerpo;
}




