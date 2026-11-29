# DS.2E1--Ejercicio-4-Servicio-de-Cach-en-Memoria

#### **Explicación y Razonamiento de la Solución:**

&gt; **Razonamiento:** Para resolver el servicio de caché centralizado se implementó el patrón **Singleton** con **inicialización diferida** (*Lazy Initialization*) utilizando una clase anidada estática (`Holder`).

* **Constructor Privado (** **CachePerfiles()** **):** Evita la instanciación libre fuera de la clase.
* **Clase Interna** **Holder** **:** Retarda la creación del mapa de caché hasta la primera llamada al método `getInstancia()`, optimizando el uso de memoria de manera segura en entornos multihilo.
* **Encapsulamiento de Datos:** El diccionario interno de perfiles permanece privado. Se proveen métodos públicos sincronizados (`almacenar`, `recuperar`, `existe`, `eliminar`) para asegurar la consistencia de las lecturas y escrituras simultáneas desde distintos módulos web.

  <img width="1280" height="248" alt="captura" src="https://github.com/user-attachments/assets/1a075d57-325e-43de-a808-452e5b74102d" />
