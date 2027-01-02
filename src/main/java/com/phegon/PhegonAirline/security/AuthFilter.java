package com.phegon.PhegonAirline.security;

import com.phegon.PhegonAirline.exceptions.CustomAuthenticationEntryPoint;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import org.springframework.security.core.AuthenticationException;
import java.io.IOException;

@Component
@RequiredArgsConstructor
public class AuthFilter extends OncePerRequestFilter {

    // Cette classe est un filtre personnalisé qui intercepte les requêtes HTTP
    // afin de récupérer et vérifier le token JWT envoyé dans l'en-tête Authorization.
    // Elle permet de gérer l'authentification des utilisateurs avant l'accès
    // aux ressources protégées de l'application.

    private final JwtUtils jwtUtils;
    private final CustomerUserDetailsService customerUserDetailsService;
    private final CustomAuthenticationEntryPoint customAuthenticationEntryPoint;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
       String token = getTokenFromRequest(request);

       if(token != null) {
         String email;

         try {
           email = jwtUtils.getUsernameFromToken(token);
         } catch (Exception ex) {
             AuthenticationException authenticationException = new BadCredentialsException(ex.getMessage());
             customAuthenticationEntryPoint.commence(request, response, authenticationException);
             return;
         }

           UserDetails userDetails = customerUserDetailsService.loadUserByUsername(email);
         if(jwtUtils.isTokenValid(token, userDetails)) {
             UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                     userDetails, null, userDetails.getAuthorities()
             );

             authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
             SecurityContextHolder.getContext().setAuthentication(authenticationToken);
         }
       }

       try {
           filterChain.doFilter(request, response);
       }catch (Exception e){
           logger.error(e.getMessage());
       }
    }

    private String getTokenFromRequest(HttpServletRequest request) {
        String tokenWithBearer = request.getHeader("Authorization");
        if(tokenWithBearer != null && tokenWithBearer.startsWith("Bearer ")) {
            return tokenWithBearer.substring(7);
        }
        return null;
    }
}
