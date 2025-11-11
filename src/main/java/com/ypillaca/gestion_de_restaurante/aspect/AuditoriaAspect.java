package com.ypillaca.gestion_de_restaurante.aspect;

import com.ypillaca.gestion_de_restaurante.entity.Bitacora;
import com.ypillaca.gestion_de_restaurante.entity.Usuario;
import com.ypillaca.gestion_de_restaurante.repository.BitacoraRepository;
import com.ypillaca.gestion_de_restaurante.repository.UsuarioRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditoriaAspect {
    
    @Autowired
    private BitacoraRepository bitacoraRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    // Pointcut para métodos de guardar (crear)
    @Pointcut("execution(* com.ypillaca.gestion_de_restaurante.service.*.guardar(..))")
    public void guardarPointcut() {}
    
    // Pointcut para métodos de actualizar
    @Pointcut("execution(* com.ypillaca.gestion_de_restaurante.service.*.actualizar(..))")
    public void actualizarPointcut() {}
    
    // Pointcut para métodos de eliminar
    @Pointcut("execution(* com.ypillaca.gestion_de_restaurante.service.*.eliminar(..))")
    public void eliminarPointcut() {}
    
    @AfterReturning(pointcut = "guardarPointcut()", returning = "result")
    public void auditarCrear(JoinPoint joinPoint, Object result) {
        try {
            String nombreServicio = joinPoint.getTarget().getClass().getSimpleName();
            String entidad = extraerNombreEntidad(nombreServicio);
            String accion = "CREAR";
            
            if (result != null) {
                Long idEntidad = obtenerIdEntidad(result);
                registrarAccion(accion, entidad, idEntidad, result.toString());
            }
        } catch (Exception e) {
            System.err.println("Error en auditoría de creación: " + e.getMessage());
        }
    }
    
    @AfterReturning(pointcut = "actualizarPointcut()")
    public void auditarActualizar(JoinPoint joinPoint) {
        try {
            String nombreServicio = joinPoint.getTarget().getClass().getSimpleName();
            String entidad = extraerNombreEntidad(nombreServicio);
            String accion = "ACTUALIZAR";
            
            Object[] args = joinPoint.getArgs();
            if (args.length > 0 && args[0] instanceof Long) {
                Long idEntidad = (Long) args[0];
                registrarAccion(accion, entidad, idEntidad, "Actualización realizada");
            }
        } catch (Exception e) {
            System.err.println("Error en auditoría de actualización: " + e.getMessage());
        }
    }
    
    @AfterReturning(pointcut = "eliminarPointcut()")
    public void auditarEliminar(JoinPoint joinPoint) {
        try {
            String nombreServicio = joinPoint.getTarget().getClass().getSimpleName();
            String entidad = extraerNombreEntidad(nombreServicio);
            String accion = "ELIMINAR";
            
            Object[] args = joinPoint.getArgs();
            if (args.length > 0 && args[0] instanceof Long) {
                Long idEntidad = (Long) args[0];
                registrarAccion(accion, entidad, idEntidad, "Eliminación realizada");
            }
        } catch (Exception e) {
            System.err.println("Error en auditoría de eliminación: " + e.getMessage());
        }
    }
    
    private String extraerNombreEntidad(String nombreServicio) {
        // Extrae el nombre de la entidad del nombre del servicio
        // Ejemplo: ClienteService -> Cliente
        if (nombreServicio.contains("Service")) {
            return nombreServicio.replace("Service", "");
        }
        return nombreServicio;
    }
    
    private Long obtenerIdEntidad(Object entidad) {
        if (entidad == null) {
            return null;
        }
        
        // Lista de métodos getId comunes
        String[] metodosId = {
            "getIdCliente",
            "getIdMesa",
            "getIdUsuario",
            "getId" + entidad.getClass().getSimpleName()
        };
        
        for (String nombreMetodo : metodosId) {
            try {
                java.lang.reflect.Method metodo = entidad.getClass().getMethod(nombreMetodo);
                Object id = metodo.invoke(entidad);
                if (id instanceof Long) {
                    return (Long) id;
                }
            } catch (Exception e) {
                // Continuar con el siguiente método
            }
        }
        
        return null;
    }
    
    private void registrarAccion(String accion, String entidad, Long idEntidad, String detalle) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            Usuario usuario = null;
            
            if (authentication != null && authentication.isAuthenticated() 
                && !authentication.getName().equals("anonymousUser")) {
                String nombreUsuario = authentication.getName();
                usuario = usuarioRepository.findByNombreUsuario(nombreUsuario)
                    .orElse(null);
            }
            
            // Si no hay usuario autenticado, crear un usuario por defecto o usar null
            if (usuario == null) {
                // Buscar un usuario admin por defecto o crear uno temporal
                usuario = usuarioRepository.findByNombreUsuario("admin")
                    .orElse(null);
            }
            
            if (usuario != null) {
                String accionCompleta = String.format("%s - %s (ID: %d) - %s", 
                    accion, entidad, idEntidad != null ? idEntidad : 0, detalle);
                
                Bitacora bitacora = new Bitacora();
                bitacora.setUsuario(usuario);
                bitacora.setAccion(accionCompleta);
                bitacora.setEntidad(entidad);
                bitacora.setIdEntidad(idEntidad);
                bitacora.setFechaHora(LocalDateTime.now());
                
                bitacoraRepository.save(bitacora);
            }
        } catch (Exception e) {
            System.err.println("Error al registrar en bitácora: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

