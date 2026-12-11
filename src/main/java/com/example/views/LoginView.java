package com.example.views;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

// Kirjautumisnäkymä

@Route("login")
@PageTitle("Kirjautuminen | DiaKaappi")
@AnonymousAllowed
public class LoginView extends VerticalLayout implements BeforeEnterObserver {

    // kirjautumislomake
    private final LoginForm loginForm = new LoginForm();

    public LoginView() {
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);

        loginForm.setAction("login");
        loginForm.setForgotPasswordButtonVisible(false);

        LoginI18n i18n = LoginI18n.createDefault();
        i18n.getForm().setTitle("Kirjautuminen");
        i18n.getForm().setUsername("Käyttäjätunnus");
        i18n.getForm().setPassword("Salasana");
        i18n.getForm().setSubmit("Kirjaudu");
        i18n.getErrorMessage().setTitle("Kirjautuminen epäonnistui");
        i18n.getErrorMessage().setMessage("Tarkista käyttäjätunnus ja salasana.");
        loginForm.setI18n(i18n);

        add(new H1("DiaKaappi"), loginForm);
    }

    // tarkistetaan kirjautumisen onnistuminen
    @Override
    public void beforeEnter(BeforeEnterEvent event) {

        if (event.getLocation()
                .getQueryParameters()
                .getParameters()
                .containsKey("error")) {

            loginForm.setError(true);
        }



}

    }
