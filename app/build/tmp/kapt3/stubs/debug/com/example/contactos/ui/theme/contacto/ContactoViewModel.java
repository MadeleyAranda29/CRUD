package com.example.contactos.ui.theme.contacto;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0012\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u0010\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000fJ0\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001b"}, d2 = {"Lcom/example/contactos/ui/theme/contacto/ContactoViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/example/contactos/data/repository/ContactoRepository;", "(Lcom/example/contactos/data/repository/ContactoRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/contactos/ui/theme/contacto/ContactoState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "abrirDialog", "", "contacto", "Lcom/example/contactos/data/local/Contacto;", "cargarContactos", "cerrarDialog", "eliminarContacto", "c", "guardarContacto", "nombre", "", "telefono", "email", "empresa", "fotoUri", "app_debug"})
public final class ContactoViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.contactos.data.repository.ContactoRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.contactos.ui.theme.contacto.ContactoState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.contactos.ui.theme.contacto.ContactoState> state = null;
    
    public ContactoViewModel(@org.jetbrains.annotations.NotNull()
    com.example.contactos.data.repository.ContactoRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.contactos.ui.theme.contacto.ContactoState> getState() {
        return null;
    }
    
    public final void cargarContactos() {
    }
    
    public final void abrirDialog(@org.jetbrains.annotations.Nullable()
    com.example.contactos.data.local.Contacto contacto) {
    }
    
    public final void cerrarDialog() {
    }
    
    public final void guardarContacto(@org.jetbrains.annotations.NotNull()
    java.lang.String nombre, @org.jetbrains.annotations.NotNull()
    java.lang.String telefono, @org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String empresa, @org.jetbrains.annotations.Nullable()
    java.lang.String fotoUri) {
    }
    
    public final void eliminarContacto(@org.jetbrains.annotations.NotNull()
    com.example.contactos.data.local.Contacto c) {
    }
}