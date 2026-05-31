package com.medmonitoring.core.storage.db;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.medmonitoring.core.storage.entity.ReminderEntity;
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
public final class ReminderDao_Impl implements ReminderDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<ReminderEntity> __insertAdapterOfReminderEntity;

  public ReminderDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfReminderEntity = new EntityInsertAdapter<ReminderEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `reminders` (`id`,`type`,`label`,`hour`,`minute`,`repeat`,`enabled`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final ReminderEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getType() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getType());
        }
        if (entity.getLabel() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getLabel());
        }
        statement.bindLong(4, entity.getHour());
        statement.bindLong(5, entity.getMinute());
        if (entity.getRepeat() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getRepeat());
        }
        final int _tmp = entity.getEnabled() ? 1 : 0;
        statement.bindLong(7, _tmp);
      }
    };
  }

  @Override
  public Object upsert(final ReminderEntity reminder,
      final Continuation<? super Unit> $completion) {
    if (reminder == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfReminderEntity.insert(_connection, reminder);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<ReminderEntity>> observeReminders() {
    final String _sql = "SELECT * FROM reminders ORDER BY hour, minute";
    return FlowUtil.createFlow(__db, false, new String[] {"reminders"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfLabel = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "label");
        final int _columnIndexOfHour = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "hour");
        final int _columnIndexOfMinute = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "minute");
        final int _columnIndexOfRepeat = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "repeat");
        final int _columnIndexOfEnabled = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "enabled");
        final List<ReminderEntity> _result = new ArrayList<ReminderEntity>();
        while (_stmt.step()) {
          final ReminderEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final String _tmpLabel;
          if (_stmt.isNull(_columnIndexOfLabel)) {
            _tmpLabel = null;
          } else {
            _tmpLabel = _stmt.getText(_columnIndexOfLabel);
          }
          final int _tmpHour;
          _tmpHour = (int) (_stmt.getLong(_columnIndexOfHour));
          final int _tmpMinute;
          _tmpMinute = (int) (_stmt.getLong(_columnIndexOfMinute));
          final String _tmpRepeat;
          if (_stmt.isNull(_columnIndexOfRepeat)) {
            _tmpRepeat = null;
          } else {
            _tmpRepeat = _stmt.getText(_columnIndexOfRepeat);
          }
          final boolean _tmpEnabled;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfEnabled));
          _tmpEnabled = _tmp != 0;
          _item = new ReminderEntity(_tmpId,_tmpType,_tmpLabel,_tmpHour,_tmpMinute,_tmpRepeat,_tmpEnabled);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getReminders(final Continuation<? super List<ReminderEntity>> $completion) {
    final String _sql = "SELECT * FROM reminders ORDER BY hour, minute";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfLabel = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "label");
        final int _columnIndexOfHour = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "hour");
        final int _columnIndexOfMinute = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "minute");
        final int _columnIndexOfRepeat = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "repeat");
        final int _columnIndexOfEnabled = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "enabled");
        final List<ReminderEntity> _result = new ArrayList<ReminderEntity>();
        while (_stmt.step()) {
          final ReminderEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final String _tmpLabel;
          if (_stmt.isNull(_columnIndexOfLabel)) {
            _tmpLabel = null;
          } else {
            _tmpLabel = _stmt.getText(_columnIndexOfLabel);
          }
          final int _tmpHour;
          _tmpHour = (int) (_stmt.getLong(_columnIndexOfHour));
          final int _tmpMinute;
          _tmpMinute = (int) (_stmt.getLong(_columnIndexOfMinute));
          final String _tmpRepeat;
          if (_stmt.isNull(_columnIndexOfRepeat)) {
            _tmpRepeat = null;
          } else {
            _tmpRepeat = _stmt.getText(_columnIndexOfRepeat);
          }
          final boolean _tmpEnabled;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfEnabled));
          _tmpEnabled = _tmp != 0;
          _item = new ReminderEntity(_tmpId,_tmpType,_tmpLabel,_tmpHour,_tmpMinute,_tmpRepeat,_tmpEnabled);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object delete(final String id, final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM reminders WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
