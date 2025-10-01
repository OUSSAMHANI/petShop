package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import beans.Orders;
import beans.Pet;
import beans.PetCategory;
import beans.Users;
import dao.*;

/**
 * Servlet implementation class Traitement
 */
@WebServlet("/traitement") // Annotation pour déployer la servlet avec une URL pattern
public class traitement extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UsersDAO metierUser;
    private PetDAO metierPet;
    private PetCategoryDAO metierCat;
    private OdersDAO metierOrder;

    /**
     * Default constructor.
     */
    public traitement() {
        super();
    }

    @Override
    public void init() throws ServletException {
        metierUser = new UsersDAO();
        metierPet = new PetDAO();
        metierCat = new PetCategoryDAO();
        metierOrder = new OdersDAO();
    }

    /**
     * Handles GET requests.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        List<PetCategory> categories = null;
		try {
			categories = metierCat.fetchAllCategories();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        request.setAttribute("modelCategories", categories);

        List<Pet> pets = null;
		try {
			pets = metierPet.fetchAllPets();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        request.setAttribute("modelPets", pets);

        HttpSession session = request.getSession();

        switch (path) {
            case "/index.ma":
                request.getRequestDispatcher("home.jsp").forward(request, response);
                break;
            case "/about.ma":
                request.getRequestDispatcher("about.jsp").forward(request, response);
                break;
            case "/register.ma":
                request.getRequestDispatcher("register.jsp").forward(request, response);
                break;
            case "/reg.ma":
                if ("POST".equalsIgnoreCase(request.getMethod())) {
                    String name = request.getParameter("username");
                    String passwd = request.getParameter("password");
                    String email = request.getParameter("email");
                    String phone = request.getParameter("phone");
                    String company = request.getParameter("company");
                    String address = request.getParameter("address");

                    Users user = new Users(name, passwd, email, phone, company, address);
                    try {
						Users newUser = metierUser.saveUser(user);
						
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

                    int userId = 0;
					try {
						userId = metierUser.authenticateUser(name, passwd);
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
                    session.setAttribute("userid", userId);
                    try {
						session.setAttribute("username", metierUser.getUserNameById(userId));
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
                    request.getRequestDispatcher("home.jsp").forward(request, response);
                }
                break;
            case "/myaccount.ma":
                request.getRequestDispatcher("login.jsp").forward(request, response);
                break;
            case "/login.ma":
                if ("POST".equalsIgnoreCase(request.getMethod())) {
                    String name = request.getParameter("username");
                    String passwd = request.getParameter("password");
                    int userId = 0;
					try {
						userId = metierUser.authenticateUser(name, passwd);
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
                    if (userId != -1) {
                        session.setAttribute("userid", userId);
                        try {
							session.setAttribute("username", metierUser.getUserNameById(userId));
						} catch (SQLException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
                        request.getRequestDispatcher("home.jsp").forward(request, response);
                    } else {
                        request.getRequestDispatcher("myaccount.ma").forward(request, response);
                    }
                }
                break;
            case "/specials.ma":
                request.getRequestDispatcher("specials.jsp").forward(request, response);
                break;
            case "/pets.ma":
                request.getRequestDispatcher("pets.jsp").forward(request, response);
                break;
            case "/contact.ma":
                request.getRequestDispatcher("contact.jsp").forward(request, response);
                break;
            case "/logout.ma":
                session.invalidate();
                request.getRequestDispatcher("home.jsp").forward(request, response);
                break;
            case "/details.ma":
                int petId = Integer.parseInt(request.getParameter("id"));
                for (Pet pet : pets) {
                    if (pet.getId() == petId) {
                        request.setAttribute("pet_selected", pet);
                        break;
                    }
                }
                request.getRequestDispatcher("detail.jsp").forward(request, response);
                break;
            case "/category.ma":
                int categoryId = Integer.parseInt(request.getParameter("id"));
                List<Pet> petsInCategory = new ArrayList<>();
                for (Pet pet : pets) {
                    if (pet.getCategoryId() == categoryId) {
                        petsInCategory.add(pet);
                    }
                }
                request.setAttribute("cat_selected", petsInCategory);
                request.getRequestDispatcher("category.jsp").forward(request, response);
                break;
            case "/order.ma":
                int userId = Integer.parseInt(request.getParameter("userid"));
                int orderedPetId = Integer.parseInt(request.getParameter("pet_id"));
                int quantity = Integer.parseInt(request.getParameter("quantity"));
			try {
				metierOrder.addOrder(userId, orderedPetId,quantity);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
                request.getRequestDispatcher("home.jsp").forward(request, response);
                break;
            case "/cart.ma":
                double total = 0;
                int cartUserId = Integer.parseInt(request.getParameter("userid"));

                List<Orders> orders = new ArrayList<>();
                try {
                    orders = metierOrder.fetchOrdersByUserId(cartUserId); // Filtrer dès la base de données
                } catch (SQLException e) {
                    e.printStackTrace();
                }

                Map<Pet, Integer> cartItems = new LinkedHashMap<>(); 

                try {
                    for (Orders order : orders) {
                        Pet pet = metierPet.findPetById(order.getPetId()); // Récupérer le pet par ID
                        if (pet != null) {
                            int quantity1 = order.getQuantity();
                            cartItems.put(pet, quantity1); // Stocker chaque pet avec sa quantité

                            // Calcul du total
                            total += pet.getPrice() * quantity1;
                        }
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }

                request.setAttribute("total", String.format("%.2f", total)); // Total formaté
                request.setAttribute("cartItems", cartItems); // Envoi des produits + quantité
                request.getRequestDispatcher("cart.jsp").forward(request, response);
                break;

            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }}

    /**
     * Handles POST requests.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
