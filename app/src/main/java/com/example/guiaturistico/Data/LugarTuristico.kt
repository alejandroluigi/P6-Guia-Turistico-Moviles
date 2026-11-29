package com.example.guiaturistico.Data

import com.example.guiaturistico.R

data class LugarTuristico(
    val id: Int,
    val nombre: String,
    val municipio: String,
    val descripcion: String,
    val imagen: Int
)

val lugaresTuristicos = listOf(

    LugarTuristico(
        1,
        "Bosque y Zoológico de la Ciudad",
        "Mexicali",
        "Espacio recreativo de Mexicali que cuenta con " +
                "áreas verdes, zoológico, juegos y espacios " +
                "para disfrutar actividades familiares y " +
                "conocer diversas especies animales.",
        R.drawable.bosque
    ),

    LugarTuristico(
        2,
        "Centro Cultural Tijuana",
        "Tijuana",
        "Complejo cultural conocido por su emblemática " +
                "estructura esférica. Ofrece exposiciones, " +
                "cine, actividades culturales, teatro y " +
                "eventos relacionados con las artes.",
        R.drawable.cecut
    ),

    LugarTuristico(
        3,
        "La Bufadora",
        "Ensenada",
        "Atractivo natural costero donde el agua del mar " +
                "sale impulsada por una cavidad rocosa, " +
                "produciendo un espectáculo de espuma y " +
                "chorros de agua que puede alcanzar " +
                "grandes alturas.",
        R.drawable.bufadora
    ),

    LugarTuristico(
        4,
        "Valle de Guadalupe",
        "Ensenada",
        "Región reconocida por sus viñedos, gastronomía, " +
                "paisajes rurales, restaurantes y experiencias " +
                "relacionadas con la producción vinícola.",
        R.drawable.valle
    ),

    LugarTuristico(
        5,
        "Malecón de Playas de Tijuana",
        "Tijuana",
        "Zona costera que permite disfrutar caminatas " +
                "junto al mar, observar el paisaje del " +
                "Pacífico y conocer espacios recreativos " +
                "en la zona de Playas de Tijuana.",
        R.drawable.malecon
    ),

    LugarTuristico(
        6,
        "Parque Nacional Constitución de 1857",
        "Ensenada",
        "Área natural protegida que alberga la Laguna " +
                "Hanson. Destaca por sus bosques, paisajes " +
                "montañosos y actividades de naturaleza.",
        R.drawable.laguna
    ),

    LugarTuristico(
        7,
        "Cataviña",
        "San Quintín",
        "Localidad de la región desértica de Baja California " +
                "con paisajes de enormes rocas, cactus, " +
                "vegetación característica y formaciones " +
                "naturales del desierto.",
        R.drawable.catavina
    ),

    LugarTuristico(
        8,
        "Museo del Sol",
        "Mexicali",
        "Espacio relacionado con la divulgación científica " +
                "y el aprendizaje, donde se pueden explorar " +
                "actividades y experiencias educativas.",
        R.drawable.museo
    ),

    LugarTuristico(
        9,
        "Puerto Nuevo",
        "Playas de Rosarito",
        "Destino costero conocido por su gastronomía, " +
                "especialmente la langosta, además de sus " +
                "restaurantes y paisajes junto al mar.",
        R.drawable.puerto
    ),

    LugarTuristico(
        10,
        "Misión de San Vicente Ferrer",
        "San Quintín",
        "Sitio histórico relacionado con las misiones " +
                "de la región, que permite conocer parte " +
                "del pasado religioso y cultural de " +
                "Baja California.",
        R.drawable.mision
    ),

    LugarTuristico(
        11,
        "El Salto",
        "Ensenada",
        "Zona natural con formaciones rocosas y paisajes " +
                "que permiten disfrutar actividades " +
                "recreativas y de contacto con la naturaleza.",
        R.drawable.salto
    ),

    LugarTuristico(
        12,
        "Parque Vicente Guerrero",
        "Ensenada",
        "Parque urbano que cuenta con espacios verdes, " +
                "áreas recreativas y zonas para disfrutar " +
                "actividades al aire libre.",
        R.drawable.guerrero
    )
)