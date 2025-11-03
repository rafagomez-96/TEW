# Práctica 1/2: Tecnologías de Servidor/Tecnologías de cliente -

## Equipo TEW1- 16

| Miembro | Correo |
|-|-|
| [Adrián Badiola Sánchez](https://github.com/SpookyAdrin) | UO266757@uniovi.es |
| [Rafael Eduardo Gómez Villegas](https://github.com/rafagomez-96) | UO284442@uniovi.es |
| [Ángel Arróspide Marco](https://github.com/uo294319) | UO294319@uniovi.es |

## Contenido

1. [Mapa de Navegación](#mapa-de-navegación1)
2. [Descripción de las acciones asociadas a las transiciones de pantalla](#descripción-de-las-acciones-asociadas-a-las-transiciones-de-pantalla-2)
3. [Decisiones de implementación](#decisiones-de-implementación3)


## Mapa de Navegación[^1]

Se puede ver el proceso de inicio de sesión.


````mermaid
stateDiagram-v2
    direction LR

    %% ============= DATA =============
    index : index.xhtml
    test  : test.xhtml
    login : login.xhtml
    outside : #42;

    state "/restricted/" as RESTRICTED
    {
        admin   : /restricted/admin/index.xhtml
        tecnico : /restricted/tecnico/index.xhtml
        user    : /restricted/user/index.xhtml
    }
    
    %% ============= FLOW =============
    outside --> login: logout
    [*] --> test
    [*] --> index
    index --> login : login

    login --> admin : ADMIN
    login --> tecnico : TECNICO
    login --> user : USER
````
Tras iniciar sesión el mapa de navegación será como se ve a continuación.

> [!CAUTION]
>
> A partir de este punto `index.xhtml` se refiere al home de cada usuario ubicado en `/restricted/<ROL>/index.xhtml`, no al índice que se encuentra en la raíz del proyecto (`/index.xhtml`)
> 
> No todas las transiciones entre páginas indicadan estan disponibles para todos los usuarios. Estas varían dependiendo del rol en la sesión.

````mermaid
stateDiagram-v2
    direction LR
    %% ============= DATA =============
    500 : 500.xhtml
    403 : 403.xhtml
    login : login.xhtml
    index : index.xhtml

    %% ============= FLOW =============
    #42; --> 500 : error
    #42; --> 403 : noaccess
    #42; --> login : logout


````

## Descripción de las acciones asociadas a las transiciones de pantalla [^2]

Lorem ipsum dolor sit amet, consectetur adipiscing elit. Vestibulum congue eu purus sed mollis. Nunc fermentum
pellentesque nibh, id laoreet massa pharetra ac. Nullam tempus orci id quam venenatis, nec euismod nisl consequat. Morbi
nec ligula rutrum, mollis tellus nec, aliquam dui. Sed et nunc non sapien congue volutpat. Proin pellentesque dictum
felis ut semper. Aenean commodo libero vel interdum porttitor. Nullam sodales ipsum et massa faucibus semper. Quisque
sit amet fringilla ligula, ut sagittis nisl. Maecenas condimentum semper laoreet. Integer ac diam nulla. Pellentesque
habitant morbi tristique senectus et netus et malesuada fames ac turpis egestas. Fusce ultricies orci dui, vitae
sagittis dolor mollis sit amet. Donec venenatis molestie imperdiet. Duis non blandit sem.

## Decisiones de implementación[^3]

Integer pellentesque sagittis gravida. Nullam vel massa augue. Aliquam in justo sit amet quam lacinia fringilla. Aenean
fermentum nulla id metus scelerisque, vel placerat nisi tempor. Mauris congue neque et porta pellentesque. Quisque
imperdiet ligula et fringilla sagittis. Integer quis enim metus. Maecenas gravida consequat egestas. In sit amet
eleifend mauris, sed bibendum nunc. Interdum et malesuada fames ac ante ipsum primis in faucibus. Curabitur fringilla
tincidunt orci id pretium. Aenean vitae semper mi, ac blandit lectus. Integer dolor diam, feugiat ut ligula nec,
accumsan interdum nisi. Nulla blandit quam id tortor commodo, sit amet porta turpis mattis. Fusce ac dignissim erat,
eget porttitor massa.

[^1]: Mapa de navegación de la aplicación.

[^2]: Descripción textual de cada una de las acciones asociadas a transiciones en el mapa de pantallas

[^3]: Descripción de las decisiones de implementación tomadas en cada una de las funcionalidades.