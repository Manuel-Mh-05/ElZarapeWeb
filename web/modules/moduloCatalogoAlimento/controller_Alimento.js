let alimentos = [];

export function CargarTablaAlimentos() {
    let ruta = "http://localhost:8080/Mexicode_Proyecto/api/alimento/getAll?filtro=2";
    fetch(ruta)
        .then(response => {
            // Verifica si la respuesta es JSON
            if (!response.ok) {
                throw new Error('Network response was not ok');
            }
            return response.json();
        })
        .then(data => {
            // Verifica si data es un array
            console.log("Datos recibidos del servidor:", data);

            if (!Array.isArray(data)) {
                throw new TypeError('Expected an array');
            }

            alimentos = data;
            console.log(data); // Check the data being received

            const tablaRegistros = document.getElementById("tblAlimento").getElementsByTagName('tbody')[0];
            tablaRegistros.innerHTML = "";

            data.forEach(producto => {
                const nuevaFila = tablaRegistros.insertRow(-1);
                nuevaFila.insertCell(0).innerHTML = producto.idProducto;
                nuevaFila.insertCell(1).innerHTML = producto.nombre;
                nuevaFila.insertCell(2).innerHTML = producto.descripcion;
                nuevaFila.insertCell(3).innerHTML = producto.foto;
                nuevaFila.insertCell(4).innerHTML = producto.precio;
                nuevaFila.insertCell(5).innerHTML = producto.categoria.idCategoria;
                nuevaFila.insertCell(6).innerHTML = producto.categoria.tipo;
                nuevaFila.insertCell(7).innerHTML = producto.activo;

                nuevaFila.addEventListener("click", () => {
                    document.getElementById("btnUpdate").classList.remove("disabled");
                    document.getElementById("btnDelete2").classList.remove("disabled");
                    document.getElementById("btnAdd").classList.add("disabled");
                    document.getElementById("txtIdAlimento").value = producto.idProducto;
                    document.getElementById("txtNombre").value = producto.nombre;
                    document.getElementById("txtDescripcion").value = producto.descripcion;
                    document.getElementById("txtImg").value = producto.foto;
                    document.getElementById("txtPrecio").value = producto.precio;
                    document.getElementById("txtCategoria").value = producto.categoria.idCategoria;
                    document.getElementById("txtTipo").value = producto.categoria.tipo;
                    document.getElementById("txtAct").value = producto.activo;
                });
            });
        })
        .catch(error => {
            console.error("ERROR AL CARGAR LA TABLA: " + error);
        });
}


export function insertarAlimento() {
    let ruta = "http://localhost:8080/Mexicode_Proyecto/api/alimento/save";
    try {
        let v_nombre = document.getElementById("txtNombre").value;
        let v_descripcion = document.getElementById("txtDescripcion").value;
        let v_foto = document.getElementById("txtImg").value;
        let v_precio = document.getElementById("txtPrecio").value;
        let v_categoria = document.getElementById("txtCategoria").value;
        let v_activo = "1";
        let datosAlimento = {
            idProducto: "0",
            nombre: v_nombre,
            descripcion: v_descripcion,
            foto: v_foto,
            precio: v_precio,
            categoria: {
                idCategoria: v_categoria
            },
            activo: v_activo
        };
        console.log(datosAlimento);
        CargarTablaAlimentos();

        let params = new URLSearchParams();
        params.append("datosAlimento", JSON.stringify(datosAlimento));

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
                    alert("Se ingresó exitosamente a: " + json.nombre);
                    CargarTablaAlimentos();

                })
                .catch(error => {
                    console.error('Error:', error);
                });
    } catch (e) {
        console.log(e);
    }
    limpiarAlimento();
    CargarTablaAlimentos();
}

export function limpiarAlimento() {
    document.getElementById("txtIdAlimento").value = "";
    document.getElementById("txtNombre").value = "";
    document.getElementById("txtDescripcion").value = "";
    document.getElementById("txtImg").value = "";
    document.getElementById("txtPrecio").value = "";
    document.getElementById("txtCategoria").value = "";
    document.getElementById("txtTipo").value = "";
    document.getElementById("txtAct").value = "";

    document.getElementById("btnUpdate").classList.add("disabled");
    document.getElementById("btnDelete2").classList.add("disabled");
    document.getElementById("btnAdd").classList.remove("disabled");
}

export function actualizarAlimento() {
    let url = "http://localhost:8080/Mexicode_Proyecto/api/alimento/save";
    let v_idProducto = document.getElementById("txtIdAlimento").value;
    let v_nombre = document.getElementById("txtNombre").value;
    let v_descripcion = document.getElementById("txtDescripcion").value;
    let v_foto = document.getElementById("txtImg").value;
    let v_precio = document.getElementById("txtPrecio").value;
    let v_categoria = document.getElementById("txtCategoria").value;
    let v_activo = "1";

    let datosAlimento = {
        idProducto: v_idProducto,
        nombre: v_nombre,
        descripcion: v_descripcion,
        foto: v_foto,
        precio: v_precio,
        categoria: {
            idCategoria: v_categoria
        },
        activo: v_activo
    };

    let params = new URLSearchParams();
    params.append("datosAlimento", JSON.stringify(datosAlimento));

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
                CargarTablaAlimentos();
            })
            .catch(error => {
                console.error('Error:', error);
            });
    limpiarAlimento();
    CargarTablaAlimentos();
}

export function eliminarAlimento() {
    let v_idProducto = document.getElementById("txtIdAlimento").value;
    let url = "http://localhost:8080/Mexicode_Proyecto/api/alimento/save";

    let datosAlimento = {
        idProducto: v_idProducto,
        activo: 0
    };
    let params = new URLSearchParams();
    params.append("datosAlimento", JSON.stringify(datosAlimento));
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
                alert("Eliminado exitosamente IdAlimento: " + json.idProducto);
                CargarTablaAlimentos();
                limpiarAlimento();
            })
            .catch(error => {
                console.error('Error:', error);
            });
}

export function imprimir() {
    let contenido = document.getElementById("tblAlimento").outerHTML;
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

export function BuscarAlimento() {
    let filtro = document.getElementById("txtBusquedaAlimento").value.toLowerCase();
    let filtroPor = document.getElementById("filtroPor").value;
    let resultados = alimentos.filter(element =>
        element[filtroPor].toString().toLowerCase().includes(filtro)
    );

    let cuerpo = "";
    resultados.forEach(function (alimento) {
        let registro = `
        <tr onclick="moduloAlimento.selectAlimento(${alimentos.indexOf(alimento)});">
            <td>${alimento.idProducto}</td>
            <td>${alimento.nombre}</td>
            <td>${alimento.descripcion}</td>
            <td>${alimento.foto}</td>
            <td>${alimento.precio}</td>
            <td>${alimento.categoria.idCategoria}</td>
            <td>${alimento.activo}</td>
        </tr>`;
        cuerpo += registro;
    });
    console.log(cuerpo);
    document.getElementById("tblAlimento").getElementsByTagName('tbody')[0].innerHTML = cuerpo;
}