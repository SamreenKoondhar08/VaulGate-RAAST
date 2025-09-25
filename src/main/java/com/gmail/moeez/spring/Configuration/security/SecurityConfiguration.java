package com.gmail.moeez.spring.Configuration.security;

import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

/**
 * Configures spring security, doing the following:
 * <li>Bypass security checks for static resources,</li>
 * <li>Restrict access to the application, allowing only logged in users,</li>
 * <li>Set up the login form</li>

 */
//@EnableWebSecurity
//@Configuration

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(securedEnabled=true, jsr250Enabled=true, prePostEnabled=true)
public class SecurityConfiguration extends WebSecurityConfigurerAdapter {
	@Autowired
	private GeneralUserManagementImplementation generalUserManagementImplementation;


	private static final String LOGIN_PROCESSING_URL = "/login";
	private static final String LOGIN_FAILURE_URL = "/login";
	private static final String LOGIN_URL = "/login";
	private static final String LOGOUT_SUCCESS_URL = "/login";

	@Override
	protected AuthenticationManager authenticationManager() throws Exception {
		return super.authenticationManager();
	}

	@Bean
	@Override
	public AuthenticationManager authenticationManagerBean() throws Exception { //
		return super.authenticationManagerBean();
	}

	@Bean
	public CustomRequestCache requestCache() { //
		return new CustomRequestCache();
	}


	@Autowired
	private CustomAuthenticationProvider authProvider;



////	Spring Class for session maintainence
	@Bean
	public SessionRegistry sessionRegistry() {
		return new SessionRegistryImpl();
	}

	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.authenticationProvider(authProvider);
	}

	/**
	 * Require login to access internal pages and configure login form.
	 */
	@Override
	protected void configure(HttpSecurity http) throws Exception {
		// Not using Spring CSRF here to be able to use plain HTML for the login page
//		http.csrf().disable()
//
//				// Register our CustomRequestCache, that saves unauthorized access attempts, so
//				// the user is redirected after login.
//				.requestCache().requestCache(new CustomRequestCache())
//
//				// Restrict access to our application.
//				.and().authorizeRequests()
//
//				// Allow all flow internal requests.
//				.requestMatchers(SecurityUtils::isFrameworkInternalRequest).permitAll()
//
//				// Allow all requests by logged in users.
//				.anyRequest().authenticated()
//
//				// Configure the login page.
//				.and().formLogin()
//				.loginPage(LOGIN_URL)
//				.permitAll()
//				.successHandler(loginSuccessHandler())
////				.successHandler(this.customAuthenticationSuccessHandler)
//				.loginProcessingUrl(LOGIN_PROCESSING_URL)
//				.failureUrl(LOGIN_FAILURE_URL)
//
//				// Configure logout
////				.and().logout().logoutSuccessUrl(LOGOUT_SUCCESS_URL);
////				.and().logout().logoutSuccessHandler(logoutSuccessHandler())
////				.logoutSuccessUrl(LOGOUT_SUCCESS_URL)
//
//				.and().logout()
//				.logoutSuccessHandler(logoutSuccessHandler())
////				.logoutSuccessHandler(this.customLogoutSuccessHandler)
//				.logoutUrl(LOGOUT_SUCCESS_URL)
//				.invalidateHttpSession(false)
//
//				//DO NOT REMOVE
////				.and().sessionManagement()
////				.maximumSessions(1).sessionRegistry(sessionRegistry())
//		;


		// Not using Spring CSRF here to be able to use plain HTML for the login page

		http.csrf().disable() //

//				//Setting Authentication Provider
//				.authenticationProvider(this.authProvider)

				// Register our CustomRequestCache that saves unauthorized access attempts, so
				// the user is redirected after login.
				.requestCache().requestCache(new CustomRequestCache()) //

				// Restrict access to our application.
				.and().authorizeRequests()

				// Allow all flow internal requests.
				.requestMatchers(SecurityUtils::isFrameworkInternalRequest).permitAll()

				// Allow all requests by logged in users.
				.anyRequest().authenticated() //

				// Configure the login page.
				.and().formLogin()
				.loginPage(LOGIN_URL).permitAll() //
				.loginProcessingUrl(LOGIN_PROCESSING_URL) //
				.failureUrl(LOGIN_FAILURE_URL)
//				.successHandler(this.customAuthenticationSuccessHandler)

				// Configure logout
				.and().logout()
//				.addLogoutHandler(this.customLogoutHandler)
				.logoutSuccessUrl(LOGOUT_SUCCESS_URL)
//				.logoutSuccessHandler(this.customLogoutSuccessHandler)
				.invalidateHttpSession(false)


				.and().sessionManagement()
				.maximumSessions(1).sessionRegistry(sessionRegistry())


		;

	}

//	@Override
//	protected void configure(HttpSecurity http) throws Exception {
//		http.authorizeRequests().anyRequest().authenticated()
//				.and().httpBasic();
//	}

	@Bean
	@Override
	public UserDetailsService userDetailsService() {
		UserDetails user =
				User.withUsername("user")
						.password("{noop}password")
						.roles("USER")
						.build();

		return new InMemoryUserDetailsManager(user);
	}



	/**
	 * Allows access to static resources, bypassing Spring security.
	 */
	@Override
	public void configure(WebSecurity web) throws Exception {
		web.ignoring().antMatchers(
				// Vaadin Flow static resources
				"/VAADIN/**",

				// the standard favicon URI
				"/favicon.ico",

				// the robots exclusion standard
				"/robots.txt",

				// web application manifest
				"/manifest.webmanifest",
				"/sw.js",
				"/offline-page.html",

				// icons and images
				"/icons/**",
				"/images/**",

				// (development mode) static resources
				"/frontend/**",

				// (development mode) webjars
				"/webjars/**",

				// (development mode) H2 debugging console
				"/h2-console/**",

				// (production mode) static resources
				"/frontend-es5/**", "/frontend-es6/**");
	}
}
