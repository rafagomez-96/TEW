# Base de Datos
## Uso
1. Inicia el entorno con `_common.bat`
2. Localiza la carpeta `S:\work\TEW16\DB\`
3. Copia todos los archivos a `S:\data\`
4. Ejecuta `S:\HSQLDB Server.bat`

## Diagrama ER
```mermaid
erDiagram
    USUARIOS {
        VARCHAR DNI PK
        VARCHAR PASSWD
        VARCHAR ROL
        VARCHAR NOMBRE
        VARCHAR APELLIDOS
    }

    INCIDENCIAS {
        INTEGER ID PK
        VARCHAR TITULO
        VARCHAR DESCRIPCION
        TIMESTAMP FECHA_CREACION
        VARCHAR CATEGORIA
        VARCHAR SOLICITANTE FK
        VARCHAR TECNICO FK
    }

    COMENTARIOS {
        INTEGER ID PK
        INTEGER INCIDENCIA FK
        VARCHAR AUTOR FK
        TIMESTAMP FECHA PK
        VARCHAR MENSAJE
    }

    HISTORIALESTADOS {
        INTEGER ID PK
        INTEGER INCIDENCIA FK
        TIMESTAMP FECHA
        VARCHAR ESTADO_ANTERIOR
        VARCHAR ESTADO_NUEVO
    }

    %% Relaciones
    USUARIOS ||--o{ INCIDENCIAS : "solicitante"
    USUARIOS ||--o{ INCIDENCIAS : "tecnico"
    USUARIOS ||--o{ COMENTARIOS : "autor"
    INCIDENCIAS ||--o{ COMENTARIOS : "incidencia"
    INCIDENCIAS ||--o{ HISTORIALESTADOS : "incidencia"
```