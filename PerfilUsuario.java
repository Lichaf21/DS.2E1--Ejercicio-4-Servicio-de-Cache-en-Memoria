public record PerfilUsuario(String id, String nombre, String correo) {
    public PerfilUsuario {
        if (id == null || id.isBlank() || nombre == null || nombre.isBlank()
                || correo == null || correo.isBlank())
            throw new IllegalArgumentException("Los datos del perfil son obligatorios");
    }
}
