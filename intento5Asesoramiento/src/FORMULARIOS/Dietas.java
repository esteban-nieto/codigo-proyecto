package FORMULARIOS;


import java.util.Random;


public class Dietas {
    public double result;
    
    public String obtenerDieta(double num1, double num2) {
        result = num1 / (num2 * num2);

        Random random = new Random();
        int dietaAleatoria = random.nextInt(5) + 1;

        double imc = result;
        String dietaRecomendada = "";

        if (imc < 18.5) {
            
            switch (dietaAleatoria) {
                
            case 1:
                dietaRecomendada += "<html><body>Estás bajo de peso. Se recomienda la Dieta hipercalórica para subir de peso.<br><br>";
                dietaRecomendada += "Incluye alimentos ricos en calorías como frutos secos, aceites saludables, aguacates y productos lácteos enteros.<br>";
                dietaRecomendada += "Aumenta el consumo de carnes magras, pescados y aves.<br>";
                dietaRecomendada += "Agrega alimentos ricos en carbohidratos, como arroz, pasta, pan integral y cereales.<br>";
                dietaRecomendada += "Añade grasas saludables a tus comidas, como aceite de oliva, mantequilla de maní y semillas.<br><br>";
                dietaRecomendada += "Recuerda que cada persona es diferente y lo que funciona para una persona puede no funcionar para otra.<br>";
                dietaRecomendada += "Es fundamental adaptar cualquier dieta a tus necesidades individuales y preferencias personales.<br>";
                dietaRecomendada += "Además, el ejercicio regular y la hidratación adecuada también son componentes importantes de cualquier programa de pérdida de peso saludable.</body></html>";
                break;
            case 2:
                dietaRecomendada += "<html><body>Estás bajo de peso. Se recomienda la Dieta rica en proteínas para subir de peso.<br><br>";
                dietaRecomendada += "Aumenta la ingesta de proteínas magras como pollo, pavo, pescado, huevos y productos lácteos.<br>";
                dietaRecomendada += "Incluye fuentes de proteínas vegetales como legumbres.<br>";
                dietaRecomendada += "Agrega batidos de proteínas a tu dieta diaria.<br>";
                dietaRecomendada += "Come porciones más grandes de proteínas en cada comida.<br><br>";
                dietaRecomendada += "Recuerda que cada persona es diferente y lo que funciona para una persona puede no funcionar para otra.<br>";
                dietaRecomendada += "Es fundamental adaptar cualquier dieta a tus necesidades individuales y preferencias personales.<br>";
                dietaRecomendada += "Además, el ejercicio regular y la hidratación adecuada también son componentes importantes de cualquier programa de pérdida de peso saludable.</body></html>";
                break;
            case 3:
                dietaRecomendada += "<html><body>Estás bajo de peso. Se recomienda la Dieta con comidas frecuentes para subir de peso.<br><br>";
                dietaRecomendada += "Realiza de 5 a 6 comidas pequeñas y equilibradas a lo largo del día.<br>";
                dietaRecomendada += "Incluye una combinación de proteínas, carbohidratos y grasas saludables en cada comida.<br>";
                dietaRecomendada += "Consume refrigerios nutritivos entre las comidas principales, como nueces, frutas secas y yogurt.<br><br>";
                dietaRecomendada += "Recuerda que cada persona es diferente y lo que funciona para una persona puede no funcionar para otra.<br>";
                dietaRecomendada += "Es fundamental adaptar cualquier dieta a tus necesidades individuales y preferencias personales.<br>";
                dietaRecomendada += "Además, el ejercicio regular y la hidratación adecuada también son componentes importantes de cualquier programa de pérdida de peso saludable.</body></html>";
                break;
            case 4:
                dietaRecomendada += "<html><body>Estás bajo de peso. Se recomienda la Dieta basada en alimentos densos en calorías para subir de peso.<br><br>";
                dietaRecomendada += "Elige alimentos con un alto contenido calórico pero también nutritivos, como los frutos secos, las semillas, el aceite de oliva y el aguacate.<br>";
                dietaRecomendada += "Incluye alimentos ricos en nutrientes como frutas y verduras, pero elige opciones más calóricas como plátanos, mangos, batatas y guisantes.<br><br>";
                dietaRecomendada += "Recuerda que cada persona es diferente y lo que funciona para una persona puede no funcionar para otra.<br>";
                dietaRecomendada += "Es fundamental adaptar cualquier dieta a tus necesidades individuales y preferencias personales.<br>";
                dietaRecomendada += "Además, el ejercicio regular y la hidratación adecuada también son componentes importantes de cualquier programa de pérdida de peso saludable.</body></html>";
                break;
            case 5:
                dietaRecomendada += "<html><body>Estás bajo de peso. Se recomienda la Dieta hipercalórica para subir de peso.<br><br>";
                dietaRecomendada += "Prepara batidos o smoothies con ingredientes altos en calorías, como leche entera, yogur griego, frutas, nueces y mantequilla de almendras.<br>";
                dietaRecomendada += "Agrega ingredientes adicionales como semillas de chía, avena, miel o aceite de coco para aumentar las calorías.<br><br>";
                dietaRecomendada += "Recuerda que cada persona es diferente y lo que funciona para una persona puede no funcionar para otra.<br>";
                dietaRecomendada += "Es fundamental adaptar cualquier dieta a tus necesidades individuales y preferencias personales.<br>";
                dietaRecomendada += "Además, el ejercicio regular y la hidratación adecuada también son componentes importantes de cualquier programa de pérdida de peso saludable.</body></html>";
                break;
            
            }
            
        } else if (imc > 25) {
            switch (dietaAleatoria) {
                case 1:
        dietaRecomendada += "<html><body>Estás por encima del peso recomendado. Se recomienda la Dieta baja en carbohidratos para bajar de peso.<br><br>";
        dietaRecomendada += "Reduce la ingesta de alimentos ricos en carbohidratos como pan, arroz, pasta, cereales y azúcares.<br>";
        dietaRecomendada += "Enfócate en consumir proteínas magras como pollo, pescado, huevos y legumbres.<br>";
        dietaRecomendada += "Aumenta la ingesta de verduras sin almidón, como espinacas, brócoli, espárragos y col rizada.<br>";
        dietaRecomendada += "Incluye fuentes saludables de grasas, como aceite de oliva, aguacate y frutos secos en cantidades moderadas.<br><br>";
        dietaRecomendada += "Recuerda que es importante seguir una dieta equilibrada y saludable, incluso si tu objetivo es ganar peso.<br>";
        dietaRecomendada += "El ejercicio regular y el levantamiento de pesas pueden ayudarte a desarrollar masa muscular.</body></html>";
        break;
    case 2:
        dietaRecomendada += "<html><body>Estás por encima del peso recomendado. Se recomienda la Dieta mediterránea para bajar de peso.<br><br>";
        dietaRecomendada += "Basa tu alimentación en alimentos frescos y no procesados.<br>";
        dietaRecomendada += "Consume una gran cantidad de frutas y verduras, preferiblemente de temporada.<br>";
        dietaRecomendada += "Opta por cereales integrales, como el trigo integral y la quinoa, en lugar de granos refinados.<br>";
        dietaRecomendada += "Incluye pescado, aves de corral, legumbres y frutos secos como fuentes de proteínas.<br>";
        dietaRecomendada += "Limita el consumo de carnes rojas y alimentos procesados.<br>";
        dietaRecomendada += "Utiliza aceite de oliva como principal fuente de grasa.<br><br>";
        dietaRecomendada += "Recuerda que es importante seguir una dieta equilibrada y saludable, incluso si tu objetivo es ganar peso.<br>";
        dietaRecomendada += "El ejercicio regular y el levantamiento de pesas pueden ayudarte a desarrollar masa muscular.</body></html>";
        break;
    case 3:
        dietaRecomendada += "<html><body>Estás por encima del peso recomendado. Se recomienda la Dieta vegetariana o vegana para bajar de peso.<br><br>";
        dietaRecomendada += "Basa tu alimentación en una amplia variedad de frutas, verduras, legumbres, granos enteros y frutos secos.<br>";
        dietaRecomendada += "Asegúrate de obtener suficiente proteína a través de fuentes vegetarianas como legumbres, quinoa y frutos secos.<br>";
        dietaRecomendada += "Considera suplementar con vitamina B12, esta se encuentra principalmente en alimentos de origen animal.<br>";
        dietaRecomendada += "Planifica tus comidas para asegurarte de obtener todos los nutrientes necesarios.<br><br>";
        dietaRecomendada += "Recuerda que es importante seguir una dieta equilibrada y saludable, incluso si tu objetivo es ganar peso.<br>";
        dietaRecomendada += "El ejercicio regular y el levantamiento de pesas pueden ayudarte a desarrollar masa muscular.</body></html>";
        break;
    case 4:
        dietaRecomendada += "<html><body>Estás por encima del peso recomendado. Se recomienda la Dieta cetogénica para bajar de peso.<br><br>";
        dietaRecomendada += "Reduce drásticamente la ingesta de carbohidratos y aumenta la cantidad de grasas saludables en tu dieta.<br>";
        dietaRecomendada += "Consume una moderada cantidad de proteínas de buena calidad.<br>";
        dietaRecomendada += "Prioriza alimentos como carne, pescado, huevos, aguacate, aceite de coco, aceite de oliva, nueces y semillas.<br>";
        dietaRecomendada += "Evita alimentos ricos en azúcar y carbohidratos refinados.<br><br>";
        dietaRecomendada += "Recuerda que es importante seguir una dieta equilibrada y saludable, incluso si tu objetivo es ganar peso.<br>";
        dietaRecomendada += "El ejercicio regular y el levantamiento de pesas pueden ayudarte a desarrollar masa muscular.</body></html>";
        break;
    case 5:
        dietaRecomendada += "<html><body>Estás por encima del peso recomendado. Se recomienda la Dieta de ayuno intermitente para bajar de peso.<br><br>";
        dietaRecomendada += "El ayuno intermitente es un patrón de alimentación que alterna períodos de ayuno con períodos de alimentación.<br>";
        dietaRecomendada += "Puedes probar diferentes enfoques, como el método 16/8,<br>";
        dietaRecomendada += "donde ayunas durante 16 horas y consumes todas tus comidas en una ventana de 8 horas.<br>";
        dietaRecomendada += "Durante el período de alimentación, enfócate en comer alimentos saludables y controlar las porciones.<br><br>";
        dietaRecomendada += "Recuerda que es importante seguir una dieta equilibrada y saludable, incluso si tu objetivo es ganar peso.<br>";
        dietaRecomendada += "El ejercicio regular y el levantamiento de pesas pueden ayudarte a desarrollar masa muscular.</body></html>";
        break;
}


            
        } else {
            switch (dietaAleatoria) {
                case 1:
        dietaRecomendada += "<html><body>Tu peso está dentro del rango recomendado. Se recomienda la Dieta equilibrada y variada para mantener el IMC.<br><br>";
        dietaRecomendada += "Incluye una amplia variedad de alimentos en tu dieta,<br>";
        dietaRecomendada += "como frutas, verduras, granos enteros, proteínas magras y grasas saludables.<br>";
        dietaRecomendada += "Controla las porciones y presta atención a las señales de saciedad para evitar comer en exceso.<br>";
        dietaRecomendada += "Evita alimentos procesados, ricos en azúcares añadidos y grasas saturadas.<br><br>";
        dietaRecomendada += "Recuerda que estos son solo ejemplos de patrones alimentarios y cada persona tiene diferentes necesidades.<br>";
        dietaRecomendada += "Adaptar tu dieta a tus preferencias y necesidades individuales es esencial para mantener un IMC estable.</body></html>";

        break;
    case 2:
        dietaRecomendada += "<html><body>Tu peso está dentro del rango recomendado. Se recomienda la Dieta mediterránea para mantener el IMC.<br><br>";
        dietaRecomendada += "Basa tu alimentación en alimentos frescos y no procesados.<br>";
        dietaRecomendada += "Consume una gran cantidad de frutas y verduras, preferiblemente de temporada.<br>";
        dietaRecomendada += "Opta por cereales integrales, como el trigo y la quinoa, en lugar de granos refinados.<br>";
        dietaRecomendada += "Limita el consumo de carnes rojas y alimentos procesados.<br>";
        dietaRecomendada += "Utiliza aceite de oliva como principal fuente de grasa.<br><br>";
        dietaRecomendada += "Recuerda que estos son solo ejemplos de patrones alimentarios y cada persona tiene diferentes necesidades.<br>";
        dietaRecomendada += "Manten un estilo de vida activo y equilibrado, con actividad física regular y descanso adecuado.</body></html>";
        break;
    case 3:
        dietaRecomendada += "<html><body>Tu peso está dentro del rango recomendado. Se recomienda la Dieta flexitariana para mantener el IMC.<br><br>";
        dietaRecomendada += "Enfócate en una dieta principalmente vegetariana, pero permite la inclusión ocasional de carne y otros productos de origen animal.<br>";
        dietaRecomendada += "Consume una variedad de alimentos vegetales, como frutas, verduras, legumbres y granos enteros.<br>";
        dietaRecomendada += "Limita el consumo de carnes rojas y procesadas, y opta por proteínas magras como pescado y pollo.<br>";
        dietaRecomendada += "Asegúrate de obtener suficientes nutrientes como hierro, vitamina B12 y omega-3 a través de fuentes vegetarianas o suplementos, si es necesario.<br><br>";
        dietaRecomendada += "Recuerda que estos son solo ejemplos de patrones alimentarios y cada persona tiene diferentes necesidades.<br>";
        dietaRecomendada += "Adaptar tu dieta a tus preferencias y necesidades individuales es esencial para mantener un IMC estable.<br>";
        dietaRecomendada += "Manten un estilo de vida activo y equilibrado, con actividad física regular y descanso adecuado.</body></html>";
        break;
    case 4:
        dietaRecomendada += "<html><body>Tu peso está dentro del rango recomendado. Se recomienda la Dieta baja en grasas saturadas para mantener el IMC.<br><br>";
        dietaRecomendada += "Limita el consumo de alimentos ricos en grasas saturadas, como carnes grasas, productos lácteos enteros y alimentos fritos.<br>";
        dietaRecomendada += "Opta por fuentes saludables de grasas insaturadas, como aguacates, nueces, semillas y aceite de oliva.<br>";
        dietaRecomendada += "Incluye pescado graso, como salmón y sardinas, que son ricos en ácidos grasos omega-3 beneficiosos para la salud.<br><br>";
        dietaRecomendada += "Recuerda que estos son solo ejemplos de patrones alimentarios y cada persona tiene diferentes necesidades.<br>";
        dietaRecomendada += "Adaptar tu dieta a tus preferencias y necesidades individuales es esencial para mantener un IMC estable.<br>";
        dietaRecomendada += "Manten un estilo de vida activo y equilibrado, con actividad física regular y descanso adecuado.</body></html>";
        break;
    case 5:
        dietaRecomendada += "<html><body>Tu peso está dentro del rango recomendado. Se recomienda la Dieta con control de calorías para mantener el IMC.<br><br>";
        dietaRecomendada += "Conoce tus necesidades calóricas y asegúrate de consumir la cantidad adecuada de calorías para mantener tu peso estable.<br>";
        dietaRecomendada += "Realiza un seguimiento de tu ingesta diaria de alimentos y utiliza herramientas como un diario alimentario,<br>";
        dietaRecomendada += "aplicaciones móviles para ayudarte a controlar las calorías.<br>";
        dietaRecomendada += "Prioriza alimentos ricos en nutrientes y bajos en calorías, como frutas, verduras, proteínas magras y granos enteros.<br>";
        dietaRecomendada += "Recuerda que estos son solo ejemplos de patrones alimentarios y cada persona tiene diferentes necesidades.<br>";
        dietaRecomendada += "Adaptar tu dieta a tus preferencias y necesidades individuales es esencial para mantener un IMC estable.<br>";
        dietaRecomendada += "Manten un estilo de vida activo y equilibrado, con actividad física regular y descanso adecuado.</body></html>";

        break;
}
        }
                return dietaRecomendada;
    }
}
    
    

