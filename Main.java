public class Main {
    public static void main(String[] args) {
        CachePerfiles cacheDeUsuarios = CachePerfiles.getInstancia();
        cacheDeUsuarios.almacenar(new PerfilUsuario("u-21", "Ana Torres", "ana@example.test"));
        cacheDeUsuarios.almacenar(new PerfilUsuario("u-22", "Luis Ríos", "luis@example.test"));
        CachePerfiles cacheDeConsultas = CachePerfiles.getInstancia();
        System.out.println("Perfil recuperado: " + cacheDeConsultas.recuperar("u-21"));
        System.out.println("Existe u-22: " + cacheDeConsultas.existe("u-22"));
        cacheDeConsultas.almacenar(new PerfilUsuario("u-21", "Ana Torres", "ana.nuevo@example.test"));
        System.out.println("Perfil actualizado: " + cacheDeUsuarios.recuperar("u-21"));
        System.out.println("Eliminación u-22: " + cacheDeUsuarios.eliminar("u-22")
                + "; perfiles restantes: " + cacheDeConsultas.cantidad());
    }
}
