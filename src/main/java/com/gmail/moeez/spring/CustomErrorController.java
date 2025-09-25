package com.gmail.moeez.spring;


import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.views.GeneralErrorView;
import com.gmail.moeez.spring.ui.views.UserManagement.Users.UsersListView;
import com.gmail.moeez.spring.ui.views.UserManagement.Users.UsersSliderDetails;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.boot.autoconfigure.web.servlet.error.ErrorViewResolver;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@Controller
public class CustomErrorController implements ErrorController {
    public CustomErrorController() {
    }

     /**
     * Below method can be used to map error views on the bases of their Status Codes
     * @param request
     * @return
     */
    @RequestMapping("/error")
    public String handleError(HttpServletRequest request) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);

        if (status != null) {
            Integer statusCode = Integer.valueOf(status.toString());

            if(statusCode == HttpStatus.INTERNAL_SERVER_ERROR.value()) {
                return GeneralErrorView.ROUTE;
            }

            /**
             *  Not using 404 here because already is managed by CustomNotFoundTarget class
             */
//          else if(statusCode == HttpStatus.NOT_FOUND.value()) {
//                return "error-404";
//            }
        }

        return GeneralErrorView.ROUTE;
    }


//    @RequestMapping("/error")
//    public String handleError() {
//        return GeneralErrorView.ROUTE;
//    }

    @Override
    public String getErrorPath() {
        return GeneralErrorView.ROUTE;
    }
}