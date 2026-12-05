# Pokémon TCG Pocket - Mini Proyecto 3

## Descripción del proyecto

Este proyecto consiste en una simulación del juego de cartas Pokémon TCG Pocket, desarrollada en Java 21.

El programa cuenta con dos modalidades de interacción: una mediante consola y otra mediante una interfaz gráfica. Para organizar el código se utiliza el patrón de arquitectura Modelo-Vista-Controlador (MVC).

## Tecnologías utilizadas

- Java 21.
- Swing para la interfaz gráfica.
- Git para el control de versiones.
- GitHub para el alojamiento del repositorio y el trabajo colaborativo.

## Integrantes

- Andry Enriquez Rodriguez.
- Julián Silva.
- Vladimir Tello.

## Arquitectura MVC

El proyecto utiliza el patrón Modelo-Vista-Controlador (MVC), que permite separar la lógica del juego de la interacción con el usuario.

Sus componentes son:

- **Modelo:** contiene las clases relacionadas con los datos y la lógica del juego.
- **Vista:** permite la interacción con el usuario mediante dos modalidades: consola e interfaz gráfica.
- **Controlador:** coordina la comunicación entre la vista y el modelo y gestiona las acciones de la partida.

La interfaz `VistaJuego` permite que el controlador trabaje con las dos modalidades de visualización.

## Digrama De Arquitectura
![Diagrama de arquitectura MVC](docs/imagenes/diagrama-mvc.png)
