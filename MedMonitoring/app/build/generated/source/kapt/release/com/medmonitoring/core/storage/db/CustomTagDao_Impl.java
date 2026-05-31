package com.medmonitoring.core.storage.db;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.medmonitoring.core.storage.entity.CustomTagEntity;
import java.lang.Class;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class CustomTagDao_Impl implements CustomTagDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<CustomTagEntity> __insertAdapterOfCustomTagEntity;

  public CustomTagDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfCustomTagEntity = new EntityInsertAdapter<CustomTagEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `custom_tags` (`id`,`groupId`,`label`,`createdAt`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final CustomTagEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getGroupId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getGroupId());
        }
        if (entity.getLabel() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getLabel());
        }
        statement.bindLong(4, entity.getCreatedAt());
      }
    };
  }

  @Override
  public Object upsert(final CustomTagEntity tag, final Continuation<? super Unit> $completion) {
    if (tag == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfCustomTagEntity.insert(_connection, tag);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<CustomTagEntity>> observeTags() {
    final String _sql = "SELECT * FROM custom_tags ORDER BY createdAt ASC";
    return FlowUtil.createFlow(__db, false, new String[] {"custom_tags"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfGroupId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "groupId");
        final int _columnIndexOfLabel = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "label");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final List<CustomTagEntity> _result = new ArrayList<CustomTagEntity>();
        while (_stmt.step()) {
          final CustomTagEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpGroupId;
          if (_stmt.isNull(_columnIndexOfGroupId)) {
            _tmpGroupId = null;
          } else {
            _tmpGroupId = _stmt.getText(_columnIndexOfGroupId);
          }
          final String _tmpLabel;
          if (_stmt.isNull(_columnIndexOfLabel)) {
            _tmpLabel = null;
          } else {
            _tmpLabel = _stmt.getText(_columnIndexOfLabel);
          }
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _item = new CustomTagEntity(_tmpId,_tmpGroupId,_tmpLabel,_tmpCreatedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getTags(final Continuation<? super List<CustomTagEntity>> $completion) {
    final String _sql = "SELECT * FROM custom_tags ORDER BY createdAt ASC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfGroupId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "groupId");
        final int _columnIndexOfLabel = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "label");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final List<CustomTagEntity> _result = new ArrayList<CustomTagEntity>();
        while (_stmt.step()) {
          final CustomTagEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpGroupId;
          if (_stmt.isNull(_columnIndexOfGroupId)) {
            _tmpGroupId = null;
          } else {
            _tmpGroupId = _stmt.getText(_columnIndexOfGroupId);
          }
          final String _tmpLabel;
          if (_stmt.isNull(_columnIndexOfLabel)) {
            _tmpLabel = null;
          } else {
            _tmpLabel = _stmt.getText(_columnIndexOfLabel);
          }
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _item = new CustomTagEntity(_tmpId,_tmpGroupId,_tmpLabel,_tmpCreatedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object clear(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM custom_tags";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
