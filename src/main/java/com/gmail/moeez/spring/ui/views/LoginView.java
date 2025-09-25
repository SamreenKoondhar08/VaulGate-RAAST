package com.gmail.moeez.spring.ui.views;

//import com.gmail.moeez.spring.LoginLayout;

import com.gmail.moeez.spring.Configuration.security.CustomRequestCache;
import com.gmail.moeez.spring.ui.components.login.loginComponent;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;

//@SpringComponent
//@UIScope
@Tag("sa-login-view")
@Route(value = "login")
@PageTitle("Login")
@CssImport("./styles/custom-styles.css")
public class LoginView extends VerticalLayout
//		implements  BeforeEnterObserver
{
	public static final String ROUTE = "login";
	private loginComponent login ;//

	@Autowired
	public LoginView(AuthenticationManager authenticationManager, CustomRequestCache requestCache) {
		login = new loginComponent(authenticationManager, requestCache);
		add(login);
	}

	public LoginView() {
	}


//	@Override
//	public void beforeEnter(BeforeEnterEvent event) {
//		if (SecurityUtils.isUserLoggedIn()) {
//			event.forwardTo(Home.class);
//		}
//	}
}
