## Instrucciones de instalación.

### Primero pasos:
1. En VSCode, si se tiene correctamente configurado un antivirus, este activara la función: ¿Confía en los autores de los archivos de esta carpeta?, por lo que es necesario indicarle al gestor de seguridad que: “Sí, confío en los autores”, esto para garantizar que estarán disponibles todas las herramientas para la edición del proyecto.

2. En Windows, es posible que el editor de código seleccionado no tenga los permisos suficientes para ejecutar comandos desde las vistas en CMD, por lo cual, se recomienda ejecutar el comando: `Set-ExecutionPolicy -Scope CurrentUser -ExecutionPolicy RemoteSigned`

3. Instalar todas las librerías necesarias, se recomienda el uso de:
   * NVM 1.2.2
   * Node v24.2.0
   * Npm 11.5.2
   
    Ejecutar el comando: `npm install`

4. Generar el Schema, archivo desde el cual se gestionarán los: Queries, Mutations, Interface y Types dentro del proyecto. Para esto es necesario correr el Backend (Esto ya que la documentación del Schema queda expuesto), y ajacutar en el Frontend el comando: `npm run codegen`:
   * Error: ¿Generate to src/graphql/schema.ts?
     * Esto indica que el Backend no esta corriendo, o no se encuentra en el puerto predefinido, para confirmarlo, verifica el Backend, archivo: application.yml.
     * En caso de que sea necesario modificar el host y el puerto, modificar el archivo codegen.ts en el Frontend.
   * En caso de que el comando sea ejecutado correctamente, y el archivo schema.ts se genere correctamente, ya estarán disponibles en el proyecto todos los datos necesarios para usarlos en el aplicativo.

5. Arrancar el Frontend, ejecutar el comando: `npm run dev`

### Recomendaciones:
1. Añadir dentro de la carpeta `src/graphql/` los `*.graphql` de las entidades o modelos que ameriten la gestión de funciones, esto siempre y cuando se hallan validado correctamente en Postman, ya que, tal como se generen podrán ser plasmadas, tanto los queries, como los mutations.

## Learn More

To learn more about Next.js, take a look at the following resources:

- [Next.js Documentation](https://nextjs.org/docs) - learn about Next.js features and API.
- [Learn Next.js](https://nextjs.org/learn) - an interactive Next.js tutorial.

You can check out [the Next.js GitHub repository](https://github.com/vercel/next.js) - your feedback and contributions are welcome!

## Deploy on Vercel

The easiest way to deploy your Next.js app is to use the [Vercel Platform](https://vercel.com/new?utm_medium=default-template&filter=next.js&utm_source=create-next-app&utm_campaign=create-next-app-readme) from the creators of Next.js.

Check out our [Next.js deployment documentation](https://nextjs.org/docs/app/building-your-application/deploying) for more details.
