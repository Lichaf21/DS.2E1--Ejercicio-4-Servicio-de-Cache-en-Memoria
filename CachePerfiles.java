import java.util.HashMap;
import java.util.Map;

public final class CachePerfiles {
    private final Map<String, PerfilUsuario> perfiles = new HashMap<>();
    private CachePerfiles() { }
    private static class Holder { private static final CachePerfiles INSTANCIA = new CachePerfiles(); }
    public static CachePerfiles getInstancia() { return Holder.INSTANCIA; }

    public synchronized void almacenar(PerfilUsuario perfil) { perfiles.put(perfil.id(), perfil); }
    public synchronized PerfilUsuario recuperar(String id) { return perfiles.get(id); }
    public synchronized boolean existe(String id) { return perfiles.containsKey(id); }
    public synchronized boolean eliminar(String id) { return perfiles.remove(id) != null; }
    public synchronized int cantidad() { return perfiles.size(); }
}
