package com.example.miprimeraplicacionmovil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Menus {
    public static List<Restaurante> getRestaurantes() {
        List<Restaurante> restaurantes = new ArrayList<>();

        // Restaurante 1: La Taquería del Sol
        List<Producto> comidas1 = Arrays.asList(
                new Producto("Taco al Pastor", 28, "Tierno cerdo adobado en achiote, piña asada y cebolla, servido en tortilla de maíz recién hecha.", R.drawable.tacopastor),
                new Producto("Quesadilla de Flor de Calabaza", 35, "Tortilla de maíz rellena de queso Oaxaca y flor de calabaza sazonada con epazote.", R.drawable.quesacalabaza),
                new Producto("Tostada de Ceviche de Camarón", 55, "Camarón marinado en limón, jitomate, cebolla y cilantro, sobre crujiente tostada de maíz.", R.drawable.cevichecamaron)
        );
        List<Producto> bebidas1 = Arrays.asList(
                new Producto("Agua de Jamaica", 22, "Infusión de flor de jamaica con un toque de azúcar mascabado.", R.drawable.aguajamaica),
                new Producto("Michelada Clásica", 50, "Cerveza, salsa inglesa, salsa picante, limón y sal al gusto.", R.drawable.micheladaclasica),
                new Producto("Limonada con Chía", 25, "Limonada fresca con semillas de chía y un toque de menta.", R.drawable.limonadachia)
        );
        List<Producto> complementos1 = Arrays.asList(
                new Producto("Guacamole Casero", 40, "Aguacate triturado con jitomate, cebolla, cilantro y limón.", R.drawable.guacamolecasero),
                new Producto("Salsa Verde Asada", 15, "Tomatillo y chile serrano asados, molidos al momento.", R.drawable.salsaverde),
                new Producto("Frijoles Refritos", 20, "Frijoles de la olla machacados y cocinados con un toque de manteca.", R.drawable.frijolesrefritos)
        );
        restaurantes.add(new Restaurante("La Taquería del Sol", comidas1, bebidas1, complementos1));

        // Restaurante 2: Mar y Tierra Grill
        List<Producto> comidas2 = Arrays.asList(
                new Producto("Filete de Res al Grill", 180, "Corte premium de res, sellado a la parrilla y acompañado de cebollitas cambray.", R.drawable.filetegrill),
                new Producto("Ensalada de Pulpo a la Parrilla", 145, "Pulpo marinado con aceite de oliva y ajo, servido sobre mezcla de lechugas y vinagreta cítrica.", R.drawable.ensaladapulpo),
                new Producto("Hamburguesa Gourmet", 120, "Pan artesanal, carne 220 g, queso cheddar, tocino crujiente y lechuga fresca.", R.drawable.hamburguesagourmet)
        );
        List<Producto> bebidas2 = Arrays.asList(
                new Producto("Vino Tinto Reserva (copa)", 95, "Selección de uvas Malbec con notas de ciruela y madera.", R.drawable.vinotinto),
                new Producto("Cerveza Artesanal IPA", 65, "India Pale Ale con amargor pronunciado y aroma a lúpulo cítrico.", R.drawable.cervezaartesanal),
                new Producto("Agua Mineral con Gas", 30, "Agua mineralizada, ideal para limpiar el paladar.", R.drawable.aguamineral)
        );
        List<Producto> complementos2 = Arrays.asList(
                new Producto("Papas a la Francesa", 45, "Papas cortadas a mano, fritas y sazonadas con sal de camarón.", R.drawable.papasfrancesa),
                new Producto("Vegetales Asados", 55, "Mezcla de calabaza, zanahoria y pimiento rojo asados con hierbas provenzales.", R.drawable.vegetalesasados),
                new Producto("Arroz Pilaf", 40, "Arroz suelto cocido en caldo de pollo, con almendras y pasas.", R.drawable.arrozpilaf)
        );
        restaurantes.add(new Restaurante("Mar y Tierra Grill", comidas2, bebidas2, complementos2));

        // Restaurante 3: Mundo Verde
        List<Producto> comidas3 = Arrays.asList(
                new Producto("Bowl de Quinoa y Kale", 95, "Quinoa roja, kale, garbanzos horneados y aderezo de tahini.", R.drawable.quinoakale),
                new Producto("Tacos de Hongos al Ajillo", 75, "Hongos portobello salteados en ajo y aceite de oliva, servidos en tortilla integral.", R.drawable.hongosajillo),
                new Producto("Enchiladas de Espinaca y Queso", 85, "Tortillas rellenas de espinaca y queso panela, bañadas en salsa verde.", R.drawable.enchiladasespinaca)
        );
        List<Producto> bebidas3 = Arrays.asList(
                new Producto("Smoothie Verde Detox", 60, "Manzana verde, pepino, espinaca y jengibre.", R.drawable.smoothiedetox),
                new Producto("Agua de Pepino con Limón", 20, "Infusión refrescante de pepino y limón.", R.drawable.pepinolimon),
                new Producto("Té Matcha Latte", 55, "Té matcha batido con leche de almendra.", R.drawable.tematchalatte)
        );
        List<Producto> complementos3 = Arrays.asList(
                new Producto("Chips de Zanahoria y Betabel", 35, "Rodajas crujientes de zanahoria y betabel al horno con un toque de sal.", R.drawable.chipszanabetabel),
                new Producto("Hummus Clásico", 45, "Puré de garbanzos con tahini, limón y aceite de oliva.", R.drawable.hummusclasico),
                new Producto("Ensalada de Pepino y Yogur", 40, "Pepino en rodajas con aderezo cremoso de yogur griego y eneldo.", R.drawable.ensaladapepino)
        );
        restaurantes.add(new Restaurante("Mundo Verde", comidas3, bebidas3, complementos3));

        return restaurantes;
    }
}
