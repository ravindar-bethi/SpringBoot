package com.student.action.configuration;


/* SecurityFilterChain defines how request should be handled*/
/* admin/** is restricted to users with Admin role, /user/** can be accessed by User and ADMIN " role */
/*@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests((requests) -> requests
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        .requestMatchers("/api/user/**").hasAnyRole("USER", "ADMIN")
                        .anyRequest().authenticated())
                .formLogin((form) -> form.loginPage("/user").permitAll())
                .logout((logout) -> logout.permitAll())
                .httpBasic(Customizer.withDefaults());
        ;
        return http.build();
    }

    @Bean
    public UserDetailsService userDeatilsService() {
        UserDetails user = User.withDefaultPasswordEncoder()
                .username("user")
                .password("password")
                .roles("USER")
                .build();

        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("adminpassword")
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(user, admin);
    }
}*/
    /*@Bean
    public SecurityFilterChain springSecurityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(authz->authz
                .requestMatchers("/api/employees/**")
                .hasAuthority("SCOPE_employee.write")
                .anyRequest().authenticated())
                .oauth2ResourceServer(oauth2->
                 oauth2.jwt(jwt-> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())));
        return http.build();
    }

    private JwtAuthenticationConverter jwtAuthenticationConverter(){
        JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();
        jwtGrantedAuthoritiesConverter.setAuthorityPrefix("ROLE_");
        jwtGrantedAuthoritiesConverter.setAuthoritiesClaimName("scope");
        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(jwtGrantedAuthoritiesConverter);
        return jwtAuthenticationConverter;
    }*/






/** @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
      http.authorizeHttpRequests((requests)->requests
              .requestMatchers("/api/admin/**").hasRole("ADMIN")
              .requestMatchers("/api/user/**").hasAnyRole("USER","ADMIN")
              .anyRequest().authenticated())
              /*.formLogin((form)->form.loginPage("/login").permitAll())
              .logout((logout)->logout.permitAll());
              .httpBasic(Customizer.withDefaults());;
      return http.build();
        }

    @Bean
    public UserDetailsService userDeatilsService(){
        UserDetails user  = User.withDefaultPasswordEncoder()
                .username("user")
                .password("password")
                .roles("USER")
                .build();

        UserDetails admin  = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("adminpassword")
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(user,admin);
        * InMemoryUserDetailsManager store of users, useful for connect this to database including JPA classes
         * like repository and entity classes for the database table
         * forLogin  enables form-based authentication with default login page
 */