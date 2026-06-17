# Ejercicio 6: Entorno de Desarrollo y NetBeans GUI Designer

Para resolver este ejercicio se debe trabajar desde NetBeans IDE usando el constructor visual de interfaces.

1. Instalar NetBeans IDE y el JDK en la computadora, si todavía no están instalados.
2. Abrir NetBeans y crear un nuevo proyecto Java.
3. Agregar un nuevo formulario de tipo `JFrame`.
4. Abrir la pestaña `Design` para usar el diseñador visual de NetBeans, también conocido como Matisse.
5. Desde la `Palette`, arrastrar componentes como `JLabel`, `JTextField` y `JButton` hacia la ventana.
6. Cambiar las propiedades de cada componente desde el panel lateral de propiedades.
7. Pasar a la vista `Source` para observar el código generado automáticamente por NetBeans.

Al revisar el código fuente se puede ver que NetBeans genera automáticamente el método `initComponents()`.
Ese método contiene la creación, configuración y ubicación de los componentes gráficos.
También se observa el uso de `GroupLayout`, un administrador de diseño pensado para interfaces creadas con herramientas visuales.

La regla más importante es no modificar manualmente el bloque gris generado por NetBeans.
Ese código está protegido porque pertenece al diseñador visual.
Si se necesita cambiar un texto, tamaño, nombre de variable, ubicación o propiedad de un componente, debe hacerse desde la vista `Design` y desde el panel de propiedades.

Conclusión: el NetBeans GUI Designer permite crear interfaces gráficas de forma visual, sin escribir manualmente todo el código de disposición. Esto facilita el diseño de ventanas, aunque exige respetar el código generado automáticamente por el IDE.
