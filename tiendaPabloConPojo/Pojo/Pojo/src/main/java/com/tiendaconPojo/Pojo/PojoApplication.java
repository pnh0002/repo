package com.tiendaconPojo.Pojo;

import com.tiendaconPojo.Pojo.modelos.Customer;
import com.tiendaconPojo.Pojo.modelos.Pedido;
import com.tiendaconPojo.Pojo.modelos.Producto;
import jakarta.persistence.Query;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.Session;

import java.util.List;
import java.util.Scanner;

//@SpringBootApplication
public class PojoApplication {

	public static void main(String[] args) {
		//SpringApplication.run(PojoApplication.class, args);

		/*
		* Caragar la configuración de Hibernate desde el archivo ""hibernate-cfg.xml", lee el archivo y carga
		* todas las propiedades: conexión, dialecto, mapeos y etc
		* */
		SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
		// Abrir una nueva transacción
		Session session = sessionFactory.openSession();
		// Iniciar la transacción
		session.beginTransaction();

		// Creamos un nuevo cliente

		Customer c1 = new Customer("Pablo", "Nieto");
		Producto p1 = new Producto("Patatas", 23.2d);
		Pedido pe1 = new Pedido("2025-01-01", 2, 3.2d , c1 , p1);



		// Almacenar el cliente
	session.persist(c1);
		session.persist(p1);
	session.persist(pe1);

		// Confirmar y cerrar
		//session.getTransaction().commit();


		// Cerramos la sesión
		//session.close();
		//System.out.println("Se ha creado el cliente");


		Scanner sc = new Scanner(System.in);
		String opcion = "";

		String nombre = "";
		String apellido = "";

		double precio = 0.0d;



		Customer cliente;
		Producto producto;
		Pedido pedido;

		do {
			System.out.println("1 . Crear Cliente.");
			System.out.println("2 . Crear Producto.");
			System.out.println("3 . Crear Pedido(cliente,producto).");
			System.out.println("4 . Actualizar el precio de un producto.");
			System.out.println("5 . Borrar pedido.");
			System.out.println("6 . Listar pedidos de un cliente.");
			System.out.println("0 . Salir.");
			System.out.print("Elección -> ");
			opcion = sc.nextLine();

			switch (opcion) {

				case "1": {
					System.out.print("Dime cual es el nombre del cliente: ");
					nombre = sc.nextLine();
					System.out.print("Dime cual es el apellido del cliente: ");
					apellido = sc.nextLine();

					cliente = new Customer(nombre, apellido);

					session.persist(cliente);
					session.getTransaction().commit();
					session.close();

					break;
				}
				case "2": {

					System.out.print("Dime cual es el nombre del producto: ");
					nombre = sc.nextLine();
					System.out.print("Dime cual es el precio del producto: ");
					precio = sc.nextDouble();
					sc.nextLine();

					producto = new Producto(nombre, precio);

					session.persist(producto);
					session.getTransaction().commit();
					session.close();
					break;
				}
				case "3": {

					String hql = "FROM Customer";
					Query consulta = session.createQuery(hql);
					List clientes = consulta.getResultList();

					System.out.println("========= Customer  ===========");
					for(Object c : clientes){
						System.out.println(c);
					}

					hql = "FROM Producto";
					Query consulta2 = session.createQuery(hql);
					List productos = consulta2.getResultList();

					System.out.println("========= Product  ===========");
					for(Object c : productos){
						System.out.println(c);
					}

					System.out.print("Dime una id cliente: ");
					int id_cliente = sc.nextInt();
					cliente = session.get(Customer.class, id_cliente);
					System.out.print("Dime una id producto: ");
					int id_producto = sc.nextInt();
					producto = session.get(Producto.class , id_producto);
					sc.nextLine();
					System.out.print("Dime una fecha: ");
					String fecha = sc.nextLine();
					System.out.print("Dime una cantidad: ");
					int cantidad = sc.nextInt();
					System.out.print("Dime una precio: ");
					double precio2 = sc.nextDouble();

					pedido = new Pedido(fecha, cantidad,precio2, cliente,producto);
					session.persist(pedido);

					session.getTransaction().commit();
					session.close();

					sc.nextLine();
					break;
				}
				case "4": {
/*
					String hql = "FROM Producto";
					Query consulta2 = session.createQuery(hql);
					List productos = consulta2.getResultList();

					System.out.println("========= Product  ===========");
					for(Object c : productos){
						System.out.println(c);
					}
*/
					System.out.print("Dime el id del producto: ");
					int id = sc.nextInt();
					System.out.print("Dime el precio del producto: ");
					double price = sc.nextDouble();


					Query q = session.createQuery(
							"update Producto set precio=:pre where id_producto=:id");
					q.setParameter("pre", id);
					q.setParameter("id", price);
					q.executeUpdate();
					session.getTransaction().commit();
					session.close();
					sc.nextLine();
					break;
				}
				case "5": {

					System.out.print("Dime el id del pedido: ");
					int id = sc.nextInt();

					Query q = session.createQuery(
							"DELETE FROM Pedido where id_pedido=:id");
					q.setParameter("id", id);
					q.executeUpdate();
					session.getTransaction().commit();
					session.close();

					sc.nextLine();
					break;
				}
				case "6": {

					System.out.print("Dime el id del pedido: ");
					int id = sc.nextInt();


					cliente = session.get(Customer.class, id);
					List<Pedido> q = session.createQuery(
							"FROM Pedido o WHERE o.id_cliente.id = :id", Pedido.class).setParameter("id", id).getResultList();

					System.out.println("============ Pedidos ===========");
					for(Pedido p : q){
						System.out.println(p);
					}

					session.getTransaction().commit();
					session.close();

					sc.nextLine();
					break;
				}
				case "0": {
					session.close();
					System.exit(0);
					break;
				}
			}



		}while(!(opcion.equals("0")));
	}

}
