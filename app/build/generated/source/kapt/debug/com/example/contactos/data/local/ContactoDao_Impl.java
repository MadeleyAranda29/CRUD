package com.example.contactos.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ContactoDao_Impl implements ContactoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Contacto> __insertionAdapterOfContacto;

  private final EntityDeletionOrUpdateAdapter<Contacto> __deletionAdapterOfContacto;

  private final EntityDeletionOrUpdateAdapter<Contacto> __updateAdapterOfContacto;

  public ContactoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfContacto = new EntityInsertionAdapter<Contacto>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `contactos` (`id`,`nombre`,`telefono`,`email`,`empresa`,`fotoUri`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Contacto entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNombre() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNombre());
        }
        if (entity.getTelefono() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getTelefono());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getEmail());
        }
        if (entity.getEmpresa() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getEmpresa());
        }
        if (entity.getFotoUri() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getFotoUri());
        }
      }
    };
    this.__deletionAdapterOfContacto = new EntityDeletionOrUpdateAdapter<Contacto>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `contactos` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Contacto entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfContacto = new EntityDeletionOrUpdateAdapter<Contacto>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `contactos` SET `id` = ?,`nombre` = ?,`telefono` = ?,`email` = ?,`empresa` = ?,`fotoUri` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Contacto entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNombre() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNombre());
        }
        if (entity.getTelefono() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getTelefono());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getEmail());
        }
        if (entity.getEmpresa() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getEmpresa());
        }
        if (entity.getFotoUri() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getFotoUri());
        }
        statement.bindLong(7, entity.getId());
      }
    };
  }

  @Override
  public Object insertar(final Contacto contacto, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfContacto.insert(contacto);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object eliminar(final Contacto contacto, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfContacto.handle(contacto);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object actualizar(final Contacto contacto, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfContacto.handle(contacto);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object listar(final Continuation<? super List<Contacto>> $completion) {
    final String _sql = "SELECT * FROM contactos";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Contacto>>() {
      @Override
      @NonNull
      public List<Contacto> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre");
          final int _cursorIndexOfTelefono = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmpresa = CursorUtil.getColumnIndexOrThrow(_cursor, "empresa");
          final int _cursorIndexOfFotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoUri");
          final List<Contacto> _result = new ArrayList<Contacto>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Contacto _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpNombre;
            if (_cursor.isNull(_cursorIndexOfNombre)) {
              _tmpNombre = null;
            } else {
              _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            }
            final String _tmpTelefono;
            if (_cursor.isNull(_cursorIndexOfTelefono)) {
              _tmpTelefono = null;
            } else {
              _tmpTelefono = _cursor.getString(_cursorIndexOfTelefono);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpEmpresa;
            if (_cursor.isNull(_cursorIndexOfEmpresa)) {
              _tmpEmpresa = null;
            } else {
              _tmpEmpresa = _cursor.getString(_cursorIndexOfEmpresa);
            }
            final String _tmpFotoUri;
            if (_cursor.isNull(_cursorIndexOfFotoUri)) {
              _tmpFotoUri = null;
            } else {
              _tmpFotoUri = _cursor.getString(_cursorIndexOfFotoUri);
            }
            _item = new Contacto(_tmpId,_tmpNombre,_tmpTelefono,_tmpEmail,_tmpEmpresa,_tmpFotoUri);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
