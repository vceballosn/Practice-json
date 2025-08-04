package test.json;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import bean.Producto;



public class Main {
	
	public static void main(String[] args) {
		System.out.println("hello vladimir ceballos ");
		
		 List<Producto> productos = Arrays.asList(
		            new Producto("Laptop", 1200.00, "Electronica"),
		            new Producto("Teclado", 45.50, "Electronica"),
		            new Producto("Mouse", 25.00, "Electronica"),
		            new Producto("Monitor", 300.00, "Electronica")
		        );

		        List<Producto> nombresProductosCaros = productos.stream() // 1. Obtener el stream de la lista
		            .filter(producto -> producto.getPrecio() < 50.00) // 2. Operación intermedia: filtrar
		            .map(producto -> new Producto(producto.getNombre(), producto.getPrecio(), producto.getCategoria()))
		            .collect(Collectors.toList()); // 4. Operación terminal: recolectar en una nueva lista
		        
		        // --- Convertir la lista a JSON usando Jackson ---
		        ObjectMapper objectMapper = new ObjectMapper();
		        // Opcional: Para una salida JSON "bonita" con indentación
		        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

		        try {
		            String jsonOutput = objectMapper.writeValueAsString(nombresProductosCaros);
		            System.out.println(jsonOutput);
		        } catch (Exception e) {
		            e.printStackTrace();
		        }

		        
	} 

}
