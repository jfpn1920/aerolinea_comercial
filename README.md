<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Aerolinea%20comercial&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>aerolinea comercial</b>, fue desarrollado en <b>java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de gestión de vuelos desde la consola. El programa cuenta con un menú principal de siete opciones que permite <b>registrar, editar, listar, buscar, eliminar y consultar un resumen</b> de los vuelos registrados. Cada vuelo almacena información como el número de vuelo, la aerolínea, la ciudad de origen, el destino, la fecha, los horarios de salida y llegada, la capacidad de pasajeros y el estado del vuelo, utilizando arreglos con una capacidad máxima de <b>10 vuelos durante la ejecución</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, además de procesos para buscar, modificar, eliminar y organizar registros. Este proyecto permite poner en práctica los conocimientos adquiridos en Java y sirve como base para desarrollar sistemas de gestión más avanzados utilizando otros lenguajes y tecnologías.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar vuelo

<p align="justify">La opción <b>1) registrar vuelo</b> permite almacenar un nuevo vuelo en el sistema. Antes de realizar el registro, el programa comprueba que la cantidad de vuelos almacenados sea menor que la capacidad del arreglo <b>vuelos.length</b>, que corresponde a <b>10 posiciones</b>. Si existe espacio disponible, utiliza la variable <b>id</b> para generar automáticamente el identificador del nuevo vuelo mediante la operación <b>total + 1</b>. Después, solicita el <b>número de vuelo, aerolínea, ciudad de origen, ciudad de destino, fecha, hora de salida, hora de llegada, capacidad de pasajeros y estado del vuelo</b>. Los datos se almacenan en la posición correspondiente de sus respectivos arreglos. Finalmente, muestra el mensaje <b>"Vuelo registrado correctamente."</b> y aumenta la variable <b>total</b> en uno. Si se alcanza la capacidad máxima, presenta el mensaje <b>"No hay espacio para registrar mas vuelos."</b>, impidiendo almacenar otro vuelo.</p>

### ✏️ Editar vuelo

<p align="justify">La opción <b>2) editar vuelo</b> permite modificar la información de un vuelo registrado. Primero, el programa comprueba si existen vuelos almacenados mediante la variable <b>total</b>. Si no hay registros, muestra el mensaje <b>"No existen vuelos registrados."</b>. En caso contrario, presenta una lista con el ID, número de vuelo, aerolínea, origen, destino, fecha, horarios, capacidad y estado de cada vuelo. Después, solicita el ID del vuelo que se desea editar y comprueba que esté dentro del rango permitido mediante la condición <b>idBuscar &gt;= 1 &amp;&amp; idBuscar &lt;= total</b>. Si la selección es válida, calcula la posición correspondiente mediante <b>posicion = idBuscar - 1</b> y solicita los nuevos datos del vuelo. La información se actualiza directamente en los nueve arreglos correspondientes. Finalmente, presenta el mensaje <b>"Vuelo actualizado correctamente."</b>. Si el ID seleccionado no corresponde a un vuelo registrado, muestra el mensaje <b>"ID no encontrada."</b>.</p>

### 📋 Listar vuelos

<p align="justify">La opción <b>3) listar vuelos</b> permite visualizar todos los vuelos registrados actualmente en el sistema. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen registros, presenta el mensaje <b>"No existen vuelos registrados."</b>. Si hay vuelos disponibles, utiliza un ciclo <b>for</b> para recorrer los arreglos desde la primera posición hasta el número total de vuelos registrados. Durante el recorrido, muestra el ID, número de vuelo, aerolínea, ciudad de origen, ciudad de destino, fecha, hora de salida, hora de llegada, capacidad de pasajeros y estado de cada vuelo. Esta función facilita consultar los registros existentes sin necesidad de buscar cada vuelo individualmente.</p>

### 🔎 Buscar vuelo

<p align="justify">La opción <b>4) buscar vuelo</b> permite localizar un vuelo específico mediante su ID. Primero, el programa comprueba si existen vuelos registrados. Si no hay información almacenada, muestra el mensaje <b>"No existen vuelos registrados."</b>. En caso contrario, solicita el identificador del vuelo que se desea buscar mediante la variable <b>idBusqueda</b> y verifica que esté dentro del rango válido utilizando la condición <b>idBusqueda &gt;= 1 &amp;&amp; idBusqueda &lt;= total</b>. Si el ID es correcto, calcula la posición correspondiente mediante <b>posicion = idBusqueda - 1</b> y muestra todos los datos del vuelo encontrado: número, aerolínea, origen, destino, fecha, horarios, capacidad y estado. Si el identificador introducido no corresponde a ningún registro, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 🗑️ Eliminar vuelo

<p align="justify">La opción <b>5) eliminar vuelo</b> permite eliminar un vuelo registrado mediante su ID. Antes de comenzar, el programa comprueba que existan vuelos almacenados. Si no hay registros, muestra el mensaje <b>"No existen vuelos registrados."</b>. Si existen vuelos disponibles, presenta una lista con la información de cada uno y solicita el ID del vuelo que se desea eliminar. Después, verifica que el identificador esté dentro del rango válido mediante la condición <b>idEliminar &gt;= 1 &amp;&amp; idEliminar &lt;= total</b>. Si el vuelo existe, calcula su posición utilizando <b>posicion = idEliminar - 1</b> y comienza el proceso de eliminación. Para mantener los registros organizados, utiliza un ciclo <b>for</b> que desplaza una posición hacia la izquierda los datos de los vuelos posteriores en los nueve arreglos: <b>vuelos, aerolineas, origenes, destinos, fechas, horasSalida, horasLlegada, capacidades y estados</b>. Posteriormente, disminuye la variable <b>total</b> en uno y muestra el mensaje <b>"Vuelo eliminado correctamente."</b>. Si el ID seleccionado no corresponde a un vuelo registrado, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 📊 Mostrar resumen

<p align="justify">La opción <b>6) mostrar resumen</b> permite consultar estadísticas generales de los vuelos registrados. Primero, el programa comprueba si existen vuelos almacenados. Si no hay registros, muestra el mensaje <b>"No existen vuelos registrados."</b>. En caso contrario, inicializa los contadores <b>programados, enCurso, finalizados y cancelados</b>, junto con el acumulador <b>pasajerosProgramados</b>, todos con valor inicial de cero. Después, utiliza un ciclo <b>for</b> para recorrer los vuelos registrados y comparar el contenido del arreglo <b>estados</b> mediante el método <b>equalsIgnoreCase()</b>. Si encuentra un estado igual a <b>"Programado"</b>, aumenta el contador correspondiente; realiza el mismo procedimiento para los estados <b>"En curso", "Finalizado" y "Cancelado"</b>. Durante el recorrido también acumula la capacidad de pasajeros de todos los vuelos mediante <b>pasajerosProgramados += capacidades[i]</b>. Finalmente, muestra el total de vuelos registrados, la cantidad de vuelos programados, en curso, finalizados y cancelados, además del total de pasajeros según la capacidad registrada.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>7) salir</b> permite finalizar la ejecución del programa y muestra el mensaje <b>"Gracias por utilizar Aerolinea Comercial."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do-while</b>, que mantiene el programa en funcionamiento mientras el usuario selecciona las diferentes operaciones disponibles. La condición <b>opcion != 7</b> permite repetir el menú mientras la opción seleccionada sea diferente de 7. Cuando el usuario selecciona esta opción, el ciclo termina y se ejecuta <b>entrada.close()</b> para cerrar el objeto Scanner utilizado para recibir los datos ingresados por el usuario.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para almacenar la opción seleccionada en el menú, controlar la cantidad de vuelos registrados, generar identificadores, seleccionar las posiciones de los vuelos que se desean editar, buscar o eliminar, y calcular las estadísticas del resumen. Cada variable cumple una función específica dentro de las operaciones de gestión de vuelos.</p>

🔢 **Opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **Total:** Controla la cantidad actual de vuelos registrados.

🆔 **Id:** Genera el identificador del nuevo vuelo mediante la suma de `total + 1`.

🔎 **IdBuscar:** Almacena el ID del vuelo que se desea editar.

🔍 **IdBusqueda:** Almacena el ID del vuelo que se desea consultar.

🗑️ **IdEliminar:** Almacena el ID del vuelo que se desea eliminar.

📍 **Posicion:** Permite obtener la posición del vuelo seleccionado mediante la operación `id - 1`.

🔄 **I:** Funciona como contador para recorrer los arreglos y procesar los registros.

📈 **Programados:** Cuenta los vuelos cuyo estado es Programado.

🛫 **EnCurso:** Cuenta los vuelos cuyo estado es En curso.

🏁 **Finalizados:** Cuenta los vuelos cuyo estado es Finalizado.

❌ **Cancelados:** Cuenta los vuelos cuyo estado es Cancelado.

👥 **PasajerosProgramados:** Acumula la capacidad de pasajeros de todos los vuelos registrados.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan nueve arreglos paralelos relacionados con la información de cada vuelo. Cada arreglo tiene una capacidad de <b>10 posiciones</b> y utiliza el mismo índice para representar los datos correspondientes a un mismo registro. Por ejemplo, la información de un vuelo almacenado en la posición <b>0</b> se encuentra distribuida entre <b>vuelos[0], aerolineas[0], origenes[0], destinos[0], fechas[0], horasSalida[0], horasLlegada[0], capacidades[0] y estados[0]</b>. Esta organización permite recorrer, buscar, modificar, mostrar y eliminar los vuelos de manera ordenada.</p>

✈️ **Vuelos[10]:** Almacena los números de los vuelos registrados.

🏢 **Aerolineas[10]:** Almacena los nombres de las aerolíneas.

📍 **Origenes[10]:** Almacena las ciudades de origen.

🌎 **Destinos[10]:** Almacena las ciudades de destino.

📅 **Fechas[10]:** Almacena las fechas de los vuelos.

🛫 **HorasSalida[10]:** Almacena las horas de salida.

🛬 **HorasLlegada[10]:** Almacena las horas de llegada.

👥 **Capacidades[10]:** Almacena la capacidad de pasajeros de cada vuelo.

📊 **Estados[10]:** Almacena los estados de los vuelos.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utilizan las estructuras <b>if</b> y <b>else</b> para comprobar si el sistema dispone de espacio antes de registrar un vuelo, verificar si existen registros antes de realizar determinadas operaciones, validar los identificadores seleccionados para editar, buscar o eliminar vuelos y determinar si el estado de un vuelo coincide con alguna de las categorías utilizadas en el resumen. Estas condiciones permiten que el programa responda de manera diferente según la cantidad de vuelos almacenados y el resultado de cada operación.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>for</b> y <b>do-while</b>. Los ciclos <b>for</b> permiten recorrer los arreglos para mostrar los vuelos registrados, realizar la reorganización de los datos durante la eliminación y calcular las estadísticas del resumen. Por otro lado, el ciclo <b>do-while</b> mantiene activo el menú principal para que el usuario pueda ejecutar diferentes operaciones antes de seleccionar la opción de salida. De esta manera, el programa puede administrar múltiples vuelos durante una misma ejecución.</p>

### 🎯 Estructura switch-case

<p align="justify">El programa utiliza la estructura <b>switch</b> para evaluar el valor almacenado en la variable <b>opcion</b> y ejecutar el bloque de instrucciones correspondiente. Cada caso representa una operación específica del sistema: <b>registrar vuelo, editar vuelo, listar vuelos, buscar vuelo, eliminar vuelo, mostrar resumen o salir</b>. También se utiliza el bloque <b>default</b> para mostrar el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no coincide con ninguna de las opciones definidas en el menú.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">El programa utiliza la creación de arreglos mediante <b>new String[10]</b> y <b>new int[10]</b> para establecer la capacidad de almacenamiento de la información de los vuelos. Se definieron <b>10 posiciones</b> para cada uno de los nueve arreglos, lo que permite administrar hasta 10 vuelos durante la ejecución. La cantidad de posiciones ocupadas se controla mediante la variable <b>total</b>, por lo que las operaciones recorren únicamente los registros comprendidos entre la primera posición y el total actual de vuelos.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona un vuelo para eliminarlo, el programa utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y continúa hasta <b>total - 1</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los nueve arreglos: <b>vuelos, aerolineas, origenes, destinos, fechas, horasSalida, horasLlegada, capacidades y estados</b>. Después, la variable <b>total</b> disminuye en uno. De esta manera, los vuelos posteriores ocupan las posiciones disponibles sin dejar espacios vacíos entre los registros activos. Los identificadores mostrados se calculan según la posición actual de cada vuelo.</p>

### 🔤 Comparación de cadenas de texto

<p align="justify">En la opción <b>6) mostrar resumen</b> se utiliza el método <b>equalsIgnoreCase()</b> para comparar los estados almacenados en el arreglo <b>estados</b> con las categorías <b>"Programado", "En curso", "Finalizado" y "Cancelado"</b>. Este método permite realizar comparaciones sin distinguir entre letras mayúsculas y minúsculas. Cuando encuentra una coincidencia, el programa incrementa el contador correspondiente al estado identificado.</p>

### ➕ Contadores y acumuladores

<p align="justify">El programa utiliza contadores y un acumulador para calcular las estadísticas generales de los vuelos. Los contadores <b>programados, enCurso, finalizados y cancelados</b> aumentan cuando el estado de un vuelo coincide con alguna de las categorías establecidas. Por otro lado, el acumulador <b>pasajerosProgramados</b> suma los valores almacenados en el arreglo <b>capacidades</b> durante el recorrido de todos los vuelos registrados. Esto permite presentar un resumen de los estados de los vuelos y la capacidad total de pasajeros.</p>

<h2 align="center">¿Cómo se implementaron las operaciones CRUD en el proyecto?</h2>

<p align="justify">Las operaciones <b>CRUD</b> se implementaron mediante las opciones del menú principal, permitiendo administrar los vuelos registrados. La operación <b>crear</b> corresponde a <b>registrar vuelo</b>, donde se introducen los datos de un nuevo vuelo; <b>leer</b> se realiza mediante las opciones <b>listar vuelos y buscar vuelo</b>, que permiten consultar los registros almacenados; <b>actualizar</b> corresponde a <b>editar vuelo</b>, donde se modifican los datos de un vuelo existente; y <b>eliminar</b> se realiza mediante la opción <b>eliminar vuelo</b>, que elimina un registro y reorganiza los datos de los arreglos. Estas operaciones utilizan variables, arreglos, condicionales y ciclos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./aerolinea_comercial.png" alt="diagrama de flujo de aerolinea comercial" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen vuelos registrados

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, listar, buscar, eliminar y mostrar resumen</b>. El programa comprueba si la variable <b>total</b> es igual a <b>0</b> y, si no existen vuelos registrados, muestra el mensaje <b>"No existen vuelos registrados."</b>. Esta comprobación evita continuar con las operaciones que necesitan información almacenada cuando el sistema está vacío.</p>

### ⚠️ Capacidad máxima de vuelos

<p align="justify">Esta validación se utiliza durante el registro de nuevos vuelos para controlar la capacidad máxima de los arreglos. El programa comprueba si <b>total &gt;= vuelos.length</b> antes de permitir agregar un nuevo registro. Si existe espacio disponible, solicita los datos del vuelo y aumenta el contador. En caso contrario, muestra el mensaje <b>"No hay espacio para registrar mas vuelos."</b>, impidiendo registrar más vuelos mientras se mantenga la capacidad máxima de 10 registros.</p>

### 🔢 Identificador de vuelo válido

<p align="justify">Esta validación se utiliza durante las operaciones de <b>editar, buscar y eliminar vuelos</b>. El programa comprueba que el identificador introducido sea mayor o igual a <b>1</b> y menor o igual al valor de <b>total</b>. Si el ID está dentro de ese rango, calcula la posición correspondiente mediante la operación <b>id - 1</b> y continúa con la operación solicitada. Si el identificador no corresponde a un vuelo registrado, presenta el mensaje <b>"ID no encontrada."</b>. Esta comprobación evita modificar, consultar o eliminar posiciones que no corresponden a vuelos registrados.</p>

### 📊 Clasificación de estados

<p align="justify">Durante la opción <b>mostrar resumen</b>, el programa compara los estados de los vuelos con las categorías <b>Programado, En curso, Finalizado y Cancelado</b> mediante el método <b>equalsIgnoreCase()</b>. Cuando encuentra una coincidencia, incrementa el contador correspondiente. Los estados diferentes de estas categorías no aumentan ninguno de los cuatro contadores, aunque la capacidad del vuelo sí se incluye en la suma general de pasajeros.</p>

### ⚠️ Opción inválida

<p align="justify">La estructura <b>switch</b> incluye el bloque <b>default</b>, que muestra el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las siete opciones definidas en el menú. Esta validación permite informar al usuario cuando selecciona una opción que no está disponible en el sistema.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de gestión de vuelos en <b>Java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, integrándolos para resolver un problema de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar y eliminar información mediante arreglos paralelos, así como generar resúmenes utilizando contadores y acumuladores. De esta manera, se establece una base para desarrollar sistemas de gestión más completos con otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20java%20%7C%20aerolinea%20comercial&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>