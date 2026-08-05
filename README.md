# CRUD - Vehículos

Una aplicación CRUD (Create- Read - Update - Delete)para gestionar vehiculos, utilizable en concesionarias, estacionamientos, lavaderos, etc.

## Sobre Mí:

Mi nombre es Tadeo Ibaceta, tengo 20 años y soy estudiante de Tecnicatura en Programación en la UTN de Avellaneda

# Resumen del proyecto

## Funcionalidades

- Alta de vehículos.
- Modificación de vehículos.
- Eliminación de vehículos.
- Listado de vehículos.
- Ordenamiento.
- Filtrado.
- Persistencia en JSON.
- Persistencia en CSV.
- Exportación a TXT.

## Diagrama UML

![Diagrama UML gestor de vehiculos](<Diagram 2026-07-15 10-34-54.png>)

## Interfaz Gráfica

La interfaz cuenta con varios campos donde se podrá ingresar texto y otros donde se debera elegir una opción de las disponibles. Luego, una vez rellenados todos los campos se podrá apretar el botón de agregar para guardar el vehiculo a la lista. Al final verá el vehiculo cargado en la tabla.

![Ejemplo de agregado de vehiculo](image-5.png)

Si quisiera modificar algún vehiculo, basta con seleccionarlo en la tabla, y la aplicación cargará todos sus datos en el formulario y se habilitará un botón para modificar y guardar los cambios.

![Ejemplo de modificacion de vehiculo](image-6.png)

Para eliminar vehiculos, se tiene que seleccionar de la lista el vehiculo deseado y presionar el botón de eliminar.

![Ejemplo de eliminación de vehiculo](image-7.png)

La tabla puede ser ordenada en base a el modelo, el titular o el kilometraje del vehiculo, siendo estos seleccionables por el usuario.

![Ejemplo ordenado de tabla](image-9.png)

Además, tambien puede ser filtrada por texto. En ejemplo se muestra como aplicando en el filtro la letra "V", trae cualquier vehiculo que contenga esta letra en alguno de sus campos. Si se presiona el boton de filtrar sin ningún filtro especificado, la aplicación mostrará la lista completa.

![Ejemplo filtrado](image-10.png)

Por último, los botones de guardado permiten almacenar la lista de vehiculos en distintos tipos de archivo, y los botones de carga, agregan la lista a la tabla.

## Archivos generados

### JSON (vehiculos.json):

- ![Ejemplo JSON](image-1.png)

### CSV (vehiculos.csv):

- ![Ejemplo CSV](image-2.png)

### TXT (reporte.txt):

-![Ejemplo TXT](image-3.png)