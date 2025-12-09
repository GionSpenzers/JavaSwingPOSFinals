import backend.Checkout;
import backend.ShoppingCart;
import ui.*;
import ui.items.CakePage;
import ui.items.DonutPage;
import ui.items.IceCreamPage;
import util.NavigationManager;

public class Main {
    public static void main(String[] args) {
        NavigationManager nav = new NavigationManager();
        ShoppingCart cart = new ShoppingCart();

        // initiate ui objects
        LoginPage login = new LoginPage(nav);
        MenuPage menu = new MenuPage(nav, cart);
        CakePage cake = new CakePage(nav, cart);
        DonutPage donut = new DonutPage(nav, cart);
        IceCreamPage iceCream = new IceCreamPage(nav, cart);
        ShoppingCartPage cartPage = new ShoppingCartPage(nav, cart);
        CheckoutSplitPage checkout = new CheckoutSplitPage(nav, cart);

        // add pages to the navmanager
        nav.addPage("login", login);
        nav.addPage("menu", menu);
        nav.addPage("cake", cake);
        nav.addPage("donut", donut);
        nav.addPage("icecream", iceCream);
        nav.addPage("cartPage", cartPage);
        nav.addPage("checkout", checkout);

        // default page when run
        nav.resize(500, 500);
        nav.navigate("login");
        nav.getMainFrame().setVisible(true);
    }
}
