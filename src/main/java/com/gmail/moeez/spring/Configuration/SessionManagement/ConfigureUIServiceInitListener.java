package com.gmail.moeez.spring.Configuration.SessionManagement;

import com.gmail.moeez.spring.Configuration.security.SecurityUtils;
import com.gmail.moeez.spring.ui.views.LoginView;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.server.ServiceInitEvent;
import com.vaadin.flow.server.VaadinServiceInitListener;
import org.springframework.stereotype.Component;

//import org.vaadin.paul.spring.ui.views.LoginView;


@Component
public class ConfigureUIServiceInitListener implements VaadinServiceInitListener {

	@Override
	public void serviceInit(ServiceInitEvent event) {
		event.getSource().addUIInitListener(uiEvent -> {
			final UI ui = uiEvent.getUI();
//			ui.add(new OfflineBanner());
			ui.addBeforeEnterListener(this::beforeEnter);
		});
	}

	/**
	 * Reroutes the user if (s)he is not authorized to access the view.
	 *
	 * @param event
	 *            before navigation event with event details
	 */

////	Working block
	private void beforeEnter(BeforeEnterEvent event) {

//		String temp2 = (LoginView.class).toString();
//		BeforeEnterEvent temp3 = (event);
//		Boolean temp4 = SecurityUtils.isUserLoggedIn();

		if (!LoginView.class.equals(event.getNavigationTarget()) //
				&& !SecurityUtils.isUserLoggedIn()) { //
			event.rerouteTo(LoginView.class); //
		}

	}
}