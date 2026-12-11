package com.example.views;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Footer;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.server.auth.AnonymousAllowed;

import com.vaadin.flow.spring.security.AuthenticationContext;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.RouterLink;

import org.springframework.security.core.userdetails.UserDetails;

// Rakenne

@AnonymousAllowed
public class MainLayout extends AppLayout {


    // kirjautuneen käyttäjän tiedot
    private final AuthenticationContext authenticationContext;

    // Konstruktori
    public MainLayout(AuthenticationContext authenticationContext) {
        this.authenticationContext = authenticationContext;
        createHeader();
        createDrawer();
    }

    // Header
    private void createHeader() {

        // Valikko
        DrawerToggle toggle = new DrawerToggle();

        // Sovelluksen nimi
        H1 title = new H1("DiaKaappi");

        // tietojen ja painikkeiden asettelu
        HorizontalLayout userArea = new HorizontalLayout();
        userArea.setAlignItems( FlexComponent.Alignment.CENTER);

        if (authenticationContext.isAuthenticated()) {
            String username = authenticationContext
                    .getAuthenticatedUser(UserDetails.class)
                    .map(UserDetails::getUsername)
                    .orElse("Tuntematon käyttäjä");

            Span userInfo = new Span("Käyttäjä: " + username);

            //Uloskirjautuminen
            Button logoutButton = new Button("Kirjaudu ulos");
            logoutButton.addClickListener(event -> authenticationContext.logout());
            userArea.add(userInfo, logoutButton);
        } else {
            // jos käyttäjä ei ole kirjautunut
            Span guestInfo = new Span("Vieras");
            RouterLink loginLink = new RouterLink(
                    "Kirjaudu", LoginView.class);

            userArea.add(guestInfo, loginLink);

        }

        // headerin asettelu
        HorizontalLayout header = new HorizontalLayout(
                toggle, title, userArea);

        header.setWidthFull();

        header.setAlignItems(
                HorizontalLayout.Alignment.CENTER);

        header.expand(title);

        header.setPadding(true);

        // Yläpalkki
        addToNavbar(header);
    }

    //Navigointi
    private void createDrawer() {

    // Navigointivalikko
    SideNav navigation = new SideNav();

    // Linkit
    navigation.addItem(
            new SideNavItem("Etusivu", "", VaadinIcon.HOME.create()),
            new SideNavItem("Hoitotarvikkeet", SupplyView.class, VaadinIcon.PACKAGE.create()),
            new SideNavItem("Lisätiedot", SupplyDetailsView.class, VaadinIcon.CLIPBOARD_TEXT.create()),
            new SideNavItem("Kategoriat", CategoryView.class, VaadinIcon.FOLDER.create()),
            new SideNavItem("Haku", SearchView.class, VaadinIcon.SEARCH.create())
            );

// Alatunniste
        Footer footer = new Footer();
        Span copyright = new Span("@DiaKaappi 2026");
        Span autohor = new Span("Tekijä: Anu-Krista");
        Span information = new Span("Harjoitustyö");

        footer.add(copyright, autohor, information);

        // ulkoasu
        footer.setWidthFull();
        footer.getStyle().set("display", "flex");
        footer.getStyle().set("flex-direction", "column");
        footer.getStyle().set("gap", "4px");
        footer.getStyle().set("padding", "12px");
        footer.getStyle().set("box-sizing", "border-box");
        footer.getStyle().set("background-color", "var(--lumo-contrast-5pct)");
        footer.getStyle().set("border-top", "1px solid var(--lumo-contrast-20pct)");
        footer.getStyle().set("font-size", "var(--lumo-font-size-s)");
        footer.getStyle().set("overflow-wrap", "anywhere");


        //Navigointi rakenne
        VerticalLayout drawerContent = new VerticalLayout();
        drawerContent.setSizeFull();
        navigation.setWidthFull();
        drawerContent.add(navigation, footer);

        drawerContent.expand(navigation);
        addToDrawer(drawerContent);



}
}
