package com.medmonitoring.core.storage.db;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.medmonitoring.core.storage.entity.RawEventEntity;
import java.lang.Class;
import java.lang.Long;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class RawEventDao_Impl implements RawEventDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<RawEventEntity> __insertAdapterOfRawEventEntity;

  public RawEventDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfRawEventEntity = new EntityInsertAdapter<RawEventEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `raw_events` (`id`,`sourceType`,`payloadJson`,`capturedAt`,`sourceTimestamp`,`schemaVersion`,`error`,`processed`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final RawEventEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getSourceType() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getSourceType());
        }
        if (entity.getPayloadJson() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getPayloadJson());
        }
        statement.bindLong(4, entity.getCapturedAt());
        if (entity.getSourceTimestamp() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getSourceTimestamp());
        }
        statement.bindLong(6, entity.getSchemaVersion());
        if (entity.getError() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getError());
        }
        final int _tmp = entity.getProcessed() ? 1 : 0;
        statement.bindLong(8, _tmp);
      }
    };
  }

  @Override
  public Object insert(final RawEventEntity raw, final Continuation<? super Unit> $completion) {
    if (raw == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfRawEventEntity.insert(_connection, raw);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object getUnprocessed(final Continuation<? super List<RawEventEntity>> $completion) {
    final String _sql = "SELECT * FROM raw_events WHERE processed = 0 ORDER BY capturedAt ASC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfSourceType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sourceType");
        final int _columnIndexOfPayloadJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "payloadJson");
        final int _columnIndexOfCapturedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "capturedAt");
        final int _columnIndexOfSourceTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sourceTimestamp");
        final int _columnIndexOfSchemaVersion = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "schemaVersion");
        final int _columnIndexOfError = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "error");
        final int _columnIndexOfProcessed = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "processed");
        final List<RawEventEntity> _result = new ArrayList<RawEventEntity>();
        while (_stmt.step()) {
          final RawEventEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpSourceType;
          if (_stmt.isNull(_columnIndexOfSourceType)) {
            _tmpSourceType = null;
          } else {
            _tmpSourceType = _stmt.getText(_columnIndexOfSourceType);
          }
          final String _tmpPayloadJson;
          if (_stmt.isNull(_columnIndexOfPayloadJson)) {
            _tmpPayloadJson = null;
          } else {
            _tmpPayloadJson = _stmt.getText(_columnIndexOfPayloadJson);
          }
          final long _tmpCapturedAt;
          _tmpCapturedAt = _stmt.getLong(_columnIndexOfCapturedAt);
          final Long _tmpSourceTimestamp;
          if (_stmt.isNull(_columnIndexOfSourceTimestamp)) {
            _tmpSourceTimestamp = null;
          } else {
            _tmpSourceTimestamp = _stmt.getLong(_columnIndexOfSourceTimestamp);
          }
          final int _tmpSchemaVersion;
          _tmpSchemaVersion = (int) (_stmt.getLong(_columnIndexOfSchemaVersion));
          final String _tmpError;
          if (_stmt.isNull(_columnIndexOfError)) {
            _tmpError = null;
          } else {
            _tmpError = _stmt.getText(_columnIndexOfError);
          }
          final boolean _tmpProcessed;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfProcessed));
          _tmpProcessed = _tmp != 0;
          _item = new RawEventEntity(_tmpId,_tmpSourceType,_tmpPayloadJson,_tmpCapturedAt,_tmpSourceTimestamp,_tmpSchemaVersion,_tmpError,_tmpProcessed);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object updateProcessedState(final String id, final boolean processed, final String error,
      final Continuation<? super Unit> $completion) {
    final String _sql = "UPDATE raw_events SET processed = ?, error = ? WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        final int _tmp = processed ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        if (error == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, error);
        }
        _argIndex = 3;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, id);
        }
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object clear(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM raw_events";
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
