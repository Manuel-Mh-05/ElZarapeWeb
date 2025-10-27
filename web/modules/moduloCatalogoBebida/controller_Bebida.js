let indexBebidaSeleccionado;
let bebidas = [];
let bebidaPId = null;
let bebidasPEstatus = null;
let idContador = 5; // consecutividad del id

export async function crearBebida() {
    let nombre = document.getElementById("txtNombre").value;
    let descripcion = document.getElementById("txtDescripcion").value;
    let foto = document.getElementById("txtImg").value;
    let precio = document.getElementById("txtPrecio").value;
    let idCategoria = document.getElementById("txtCategoria").value;
    const bebida = {
        nombre: nombre,
        descripcion: descripcion,
        foto: foto,
        precio: precio,
        categoria: {
            idCategoria: idCategoria
        }
    };
    console.log(JSON.stringify(bebida));
    const datos_servicio = {datosProducto: JSON.stringify(bebida)};
    const parametro = new URLSearchParams(datos_servicio);
    const options = {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded;charset=UTF-8'},
        body: parametro
    };
    fetch('http://localhost:8080/Mexicode_Proyecto/api/bebida/insertar', options)
            .then(response => response.json())
            .then(response2 => {
                console.log(response2);
        console.log(bebida)
                loadBebidas();
                clean();
            });
}


export function loadBebidas() {
    $.get('/Mexicode_Proyecto/api/bebida/getAll?filtro=1', function (data) {
        bebidas = data;
        const tbody = $('#tblBebida');
        tbody.empty();
        data.forEach(producto => {
            const categoriaId = producto.categoria.idCategoria;
            const categoriaTipo = producto.categoria.tipo;
            tbody.append(`
<tr data-id="${producto.idProducto}" data-activo=${producto.activo}">
            <td>${producto.idProducto}</td>
            <td>${producto.nombre}</td>
            <td>${producto.descripcion}</td>
            <td>${producto.foto}</td>
            <td>${producto.precio}</td>
            <td>${categoriaId}</td>
            <td>${categoriaTipo}</td>
            <td>${producto.activo}</td>
            </tr>
`);
        });
        //Añadir evento click a las filas de la tabla
        $('#tblBebida').on('click', 'tr', function () {
            bebidaPId = $(this).data('id');
            bebidasPEstatus = $(this).data('activo');
            const producto = bebidas.find(prod => prod.idProducto === bebidaPId);
            const categoriaId = producto.categoria.idCategoria;
            const categoriaTipo = producto.categoria.tipo;
            if (!producto) {
                console.error('Producto no encontrado');
                return;
            }
            console.log(producto);
            //Llenar los inputs con la bebida seleccionada
            $('#txtIdBebida').val(producto.idProducto);
            $('#txtNombre').val(producto.nombre);
            $('#txtDescripcion').val(producto.descripcion);
            $('#txtImg').val(producto.foto);
            $('#txtPrecio').val(producto.precio);
            $('#txtCategoria').val(categoriaId);
            $('#txtTipo').val(categoriaTipo);
            $('#txtAct').val(producto.activo);
            document.getElementById("btnUpdate").classList.remove("disabled");
            document.getElementById("btnDelete2").classList.remove("disabled");
        });
    }).fail(function () {
        console.log('Error al cargar Productos Bebidas.');
    });
}

fetch("modules/moduloCatalogoBebida/data_Bebida.json")
        .then(function (response) {
            return response.json();
        })
        .then(function (jsondata) {
            bebidas = jsondata;
            loadBebidas();
        });

export function clean() {
    document.getElementById("txtIdBebida").value = "";
    document.getElementById("txtNombre").value = "";
    document.getElementById("txtDescripcion").value = "";
    document.getElementById("txtPrecio").value = "";
    document.getElementById("txtCategoria").value = "";
    document.getElementById("txtTipo").value = "";
    document.getElementById("txtImg").value = "";
    document.getElementById("txtAct").value = "";
    document.getElementById("btnUpdate").classList.add("disabled");
    document.getElementById("btnDelete2").classList.add("disabled");
    document.getElementById("btnAdd").classList.remove("disabled");
    indexBebidaSeleccionado = 0;
}


export function updateBebida() {
    let nombre = document.getElementById("txtNombre").value;
    let descripcion = document.getElementById("txtDescripcion").value;
    let foto = document.getElementById("txtImg").value;
    let precio = document.getElementById("txtPrecio").value;
    let idCategoria = document.getElementById("txtCategoria").value;
    let activo = document.getElementById("txtAct").value;
    const bebida = {
        nombre: nombre,
        descripcion: descripcion,
        foto: foto,
        precio: precio,
        categoria: {
            idCategoria: idCategoria
        },
        idProducto: bebidaPId,
        activo: activo
    };
    console.log(JSON.stringify(bebida));

    const datos_servicio = {datosProducto: JSON.stringify(bebida)};
    const parametro = new URLSearchParams(datos_servicio);
    const options = {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded;charset=UTF-8'},
        body: parametro
    };

    fetch('/Mexicode_Proyecto/api/bebida/update', options)
            .then(response => response.json())
            .then(response2 => {
                console.log(response2);
                loadBebidas();
                clean();
            });
}




export function deleteBebida() {
    if (bebidaPId === null) {
        console.error("No se ha seleccionado ningun elemento para eliminar");
        return;
    }
    const data = {estatus: '0', idProducto: bebidaPId};
    console.log(JSON.stringify(data));
    const datos_servicio = {datosProducto: JSON.stringify(data)};
    const parametro = new URLSearchParams(datos_servicio);
    const options = {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded;charset=UTF-8'
        },
        body: parametro
    };
    fetch('/Mexicode_Proyecto/api/bebida/delete', options)
            .then(response => response.json())
            .then(response2 => {
                console.log(response2);
                loadBebidas();
                clean();
            })
            .catch(error => console.error('Error:', error));
}

export function searchBebida() {
    let filtro = document.getElementById("txtBusquedaBebida").value.toLowerCase();
    let filtroPor = document.getElementById("filtroPor").value;
    let resultados = [];
    if (filtroPor === "nombre") {
        resultados = bebidas.filter(bebida => bebida.nombre.toLowerCase().includes(filtro));
    } else if (filtroPor === "precio") {
        resultados = bebidas.filter(bebida => bebida.precio.toString().toLowerCase().includes(filtro));
    } else if (filtroPor === "categoria") {
        resultados = bebidas.filter(bebida => bebida.categoria.idCategoria.toString().toLowerCase().includes(filtro));
    } else {
        resultados = bebidas; // Muestra todos si no hay filtro o filtro no válido
    }

    let cuerpo = "";
    resultados.forEach(function (bebida, index) {
        let registro =
                '<tr onclick="moduloCatalogoBebida.selectBebida(' + index + ');">' +
                '<td>' + bebida.idProducto + '</td>' +
                '<td>' + bebida.nombre + '</td>' +
                '<td>' + bebida.descripcion + '</td>' +
                '<td>' + bebida.foto + '</td>' + //'<img  class="imagenesTabla" src="' + + '" alt=""/>'
                '<td>' + bebida.precio + '</td>' +
                '<td>' + bebida.categoria.idCategoria + '</td>' +
                '<td>' + bebida.activo + '</td>' +
                '</tr>';
        cuerpo += registro;
    });
    console.log(cuerpo);
    document.getElementById("tblBebida").innerHTML = cuerpo;
}

export function imprimir() {
    let contenido = document.getElementById("tblBebida").outerHTML;
    let ventana = window.open("", "", "width=800,height=600");
    ventana.document.write("<html><head><title>Resultados de búsqueda</title></head><body>");
    ventana.document.write("<h1>Resultados de búsqueda</h1>");
    ventana.document.write("<table border='1' cellpadding='5' cellspacing='0'>");
    ventana.document.write("<tr><th>ID Bebida</th><th>Foto</th><th>Nombre</th><th>Descripción</th><th>Precio</th><th>Categoria</th><th>Estatus</th></tr>");
    ventana.document.write(contenido);
    ventana.document.write("</table>");
    ventana.document.write("</body></html>");
    ventana.document.close();
    ventana.print();
}


