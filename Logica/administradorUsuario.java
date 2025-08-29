package Logica;

public class administradorUsuario extends Usuario {
    private int nivelAcceso;
    
    public administradorUsuario(String id, String nombre, String email, String passwordHash, String rol, java.util.Date fechaRegistro, boolean estadoCuenta, int nivelAcceso) {
        super(id, nombre, email, passwordHash, rol, fechaRegistro, estadoCuenta);
        this.nivelAcceso = nivelAcceso;
    }
    // Métodos específicos del Administrador de Usuarios
    public void SuspenderUsuario(Usuario usuario) {
        if(usuario.estadoCuenta==false){
        System.out.println("El usuario ya está suspendido"
        );    
            }else{
            usuario.estadoCuenta = false;
            System.out.println("El usuario ha sido suspendido");
        }
    }

    public void ReactivarUsuario(Usuario usuario) {
        // Lógica para reactivar un usuario
    if(usuario.estadoCuenta==true){
            System.out.println("El usuario ya está activo");
    }else{
        usuario.estadoCuenta = true;
        System.out.println("El usuario ha sido reactivado");
        }
    }

    public void setNivelAcceso(int nivelAcceso) {
        while(nivelAcceso <1 || nivelAcceso >5){
            System.out.println("Nivel de acceso inválido. Debe estar entre 1 y 5.");
            return;
        }
        this.nivelAcceso = nivelAcceso;
    }
    public int getNivelAcceso() {
        return this.nivelAcceso;
    }
}
