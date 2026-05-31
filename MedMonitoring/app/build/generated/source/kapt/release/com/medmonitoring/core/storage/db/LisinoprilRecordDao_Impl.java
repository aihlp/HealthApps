package com.medmonitoring.core.storage.db;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.medmonitoring.core.storage.entity.LisinoprilRecordEntity;
import java.lang.Class;
import java.lang.Double;
import java.lang.Integer;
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
public final class LisinoprilRecordDao_Impl implements LisinoprilRecordDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<LisinoprilRecordEntity> __insertAdapterOfLisinoprilRecordEntity;

  public LisinoprilRecordDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfLisinoprilRecordEntity = new EntityInsertAdapter<LisinoprilRecordEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `lisinopril_records` (`id`,`timestamp`,`medicationName`,`medicationStatus`,`doseValue`,`doseUnit`,`systolic`,`diastolic`,`pulse`,`healthyTagsJson`,`unhealthyTagsJson`,`symptomTagsJson`,`otherMedicationTagsJson`,`sideEffectTagsJson`,`customTagsJson`,`note`,`createdAt`,`updatedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final LisinoprilRecordEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        statement.bindLong(2, entity.getTimestamp());
        if (entity.getMedicationName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getMedicationName());
        }
        if (entity.getMedicationStatus() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getMedicationStatus());
        }
        if (entity.getDoseValue() == null) {
          statement.bindNull(5);
        } else {
          statement.bindDouble(5, entity.getDoseValue());
        }
        if (entity.getDoseUnit() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getDoseUnit());
        }
        if (entity.getSystolic() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getSystolic());
        }
        if (entity.getDiastolic() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getDiastolic());
        }
        if (entity.getPulse() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getPulse());
        }
        if (entity.getHealthyTagsJson() == null) {
          statement.bindNull(10);
        } else {
          statement.bindText(10, entity.getHealthyTagsJson());
        }
        if (entity.getUnhealthyTagsJson() == null) {
          statement.bindNull(11);
        } else {
          statement.bindText(11, entity.getUnhealthyTagsJson());
        }
        if (entity.getSymptomTagsJson() == null) {
          statement.bindNull(12);
        } else {
          statement.bindText(12, entity.getSymptomTagsJson());
        }
        if (entity.getOtherMedicationTagsJson() == null) {
          statement.bindNull(13);
        } else {
          statement.bindText(13, entity.getOtherMedicationTagsJson());
        }
        if (entity.getSideEffectTagsJson() == null) {
          statement.bindNull(14);
        } else {
          statement.bindText(14, entity.getSideEffectTagsJson());
        }
        if (entity.getCustomTagsJson() == null) {
          statement.bindNull(15);
        } else {
          statement.bindText(15, entity.getCustomTagsJson());
        }
        if (entity.getNote() == null) {
          statement.bindNull(16);
        } else {
          statement.bindText(16, entity.getNote());
        }
        statement.bindLong(17, entity.getCreatedAt());
        statement.bindLong(18, entity.getUpdatedAt());
      }
    };
  }

  @Override
  public Object upsert(final LisinoprilRecordEntity record,
      final Continuation<? super Unit> $completion) {
    if (record == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfLisinoprilRecordEntity.insert(_connection, record);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<LisinoprilRecordEntity>> observeRecords() {
    final String _sql = "SELECT * FROM lisinopril_records ORDER BY timestamp DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"lisinopril_records"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final int _columnIndexOfMedicationName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "medicationName");
        final int _columnIndexOfMedicationStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "medicationStatus");
        final int _columnIndexOfDoseValue = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "doseValue");
        final int _columnIndexOfDoseUnit = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "doseUnit");
        final int _columnIndexOfSystolic = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "systolic");
        final int _columnIndexOfDiastolic = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "diastolic");
        final int _columnIndexOfPulse = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "pulse");
        final int _columnIndexOfHealthyTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "healthyTagsJson");
        final int _columnIndexOfUnhealthyTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "unhealthyTagsJson");
        final int _columnIndexOfSymptomTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "symptomTagsJson");
        final int _columnIndexOfOtherMedicationTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "otherMedicationTagsJson");
        final int _columnIndexOfSideEffectTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sideEffectTagsJson");
        final int _columnIndexOfCustomTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "customTagsJson");
        final int _columnIndexOfNote = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "note");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final int _columnIndexOfUpdatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAt");
        final List<LisinoprilRecordEntity> _result = new ArrayList<LisinoprilRecordEntity>();
        while (_stmt.step()) {
          final LisinoprilRecordEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          final String _tmpMedicationName;
          if (_stmt.isNull(_columnIndexOfMedicationName)) {
            _tmpMedicationName = null;
          } else {
            _tmpMedicationName = _stmt.getText(_columnIndexOfMedicationName);
          }
          final String _tmpMedicationStatus;
          if (_stmt.isNull(_columnIndexOfMedicationStatus)) {
            _tmpMedicationStatus = null;
          } else {
            _tmpMedicationStatus = _stmt.getText(_columnIndexOfMedicationStatus);
          }
          final Double _tmpDoseValue;
          if (_stmt.isNull(_columnIndexOfDoseValue)) {
            _tmpDoseValue = null;
          } else {
            _tmpDoseValue = _stmt.getDouble(_columnIndexOfDoseValue);
          }
          final String _tmpDoseUnit;
          if (_stmt.isNull(_columnIndexOfDoseUnit)) {
            _tmpDoseUnit = null;
          } else {
            _tmpDoseUnit = _stmt.getText(_columnIndexOfDoseUnit);
          }
          final Integer _tmpSystolic;
          if (_stmt.isNull(_columnIndexOfSystolic)) {
            _tmpSystolic = null;
          } else {
            _tmpSystolic = (int) (_stmt.getLong(_columnIndexOfSystolic));
          }
          final Integer _tmpDiastolic;
          if (_stmt.isNull(_columnIndexOfDiastolic)) {
            _tmpDiastolic = null;
          } else {
            _tmpDiastolic = (int) (_stmt.getLong(_columnIndexOfDiastolic));
          }
          final Integer _tmpPulse;
          if (_stmt.isNull(_columnIndexOfPulse)) {
            _tmpPulse = null;
          } else {
            _tmpPulse = (int) (_stmt.getLong(_columnIndexOfPulse));
          }
          final String _tmpHealthyTagsJson;
          if (_stmt.isNull(_columnIndexOfHealthyTagsJson)) {
            _tmpHealthyTagsJson = null;
          } else {
            _tmpHealthyTagsJson = _stmt.getText(_columnIndexOfHealthyTagsJson);
          }
          final String _tmpUnhealthyTagsJson;
          if (_stmt.isNull(_columnIndexOfUnhealthyTagsJson)) {
            _tmpUnhealthyTagsJson = null;
          } else {
            _tmpUnhealthyTagsJson = _stmt.getText(_columnIndexOfUnhealthyTagsJson);
          }
          final String _tmpSymptomTagsJson;
          if (_stmt.isNull(_columnIndexOfSymptomTagsJson)) {
            _tmpSymptomTagsJson = null;
          } else {
            _tmpSymptomTagsJson = _stmt.getText(_columnIndexOfSymptomTagsJson);
          }
          final String _tmpOtherMedicationTagsJson;
          if (_stmt.isNull(_columnIndexOfOtherMedicationTagsJson)) {
            _tmpOtherMedicationTagsJson = null;
          } else {
            _tmpOtherMedicationTagsJson = _stmt.getText(_columnIndexOfOtherMedicationTagsJson);
          }
          final String _tmpSideEffectTagsJson;
          if (_stmt.isNull(_columnIndexOfSideEffectTagsJson)) {
            _tmpSideEffectTagsJson = null;
          } else {
            _tmpSideEffectTagsJson = _stmt.getText(_columnIndexOfSideEffectTagsJson);
          }
          final String _tmpCustomTagsJson;
          if (_stmt.isNull(_columnIndexOfCustomTagsJson)) {
            _tmpCustomTagsJson = null;
          } else {
            _tmpCustomTagsJson = _stmt.getText(_columnIndexOfCustomTagsJson);
          }
          final String _tmpNote;
          if (_stmt.isNull(_columnIndexOfNote)) {
            _tmpNote = null;
          } else {
            _tmpNote = _stmt.getText(_columnIndexOfNote);
          }
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          final long _tmpUpdatedAt;
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt);
          _item = new LisinoprilRecordEntity(_tmpId,_tmpTimestamp,_tmpMedicationName,_tmpMedicationStatus,_tmpDoseValue,_tmpDoseUnit,_tmpSystolic,_tmpDiastolic,_tmpPulse,_tmpHealthyTagsJson,_tmpUnhealthyTagsJson,_tmpSymptomTagsJson,_tmpOtherMedicationTagsJson,_tmpSideEffectTagsJson,_tmpCustomTagsJson,_tmpNote,_tmpCreatedAt,_tmpUpdatedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getRecords(final Continuation<? super List<LisinoprilRecordEntity>> $completion) {
    final String _sql = "SELECT * FROM lisinopril_records ORDER BY timestamp DESC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final int _columnIndexOfMedicationName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "medicationName");
        final int _columnIndexOfMedicationStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "medicationStatus");
        final int _columnIndexOfDoseValue = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "doseValue");
        final int _columnIndexOfDoseUnit = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "doseUnit");
        final int _columnIndexOfSystolic = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "systolic");
        final int _columnIndexOfDiastolic = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "diastolic");
        final int _columnIndexOfPulse = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "pulse");
        final int _columnIndexOfHealthyTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "healthyTagsJson");
        final int _columnIndexOfUnhealthyTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "unhealthyTagsJson");
        final int _columnIndexOfSymptomTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "symptomTagsJson");
        final int _columnIndexOfOtherMedicationTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "otherMedicationTagsJson");
        final int _columnIndexOfSideEffectTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sideEffectTagsJson");
        final int _columnIndexOfCustomTagsJson = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "customTagsJson");
        final int _columnIndexOfNote = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "note");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final int _columnIndexOfUpdatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAt");
        final List<LisinoprilRecordEntity> _result = new ArrayList<LisinoprilRecordEntity>();
        while (_stmt.step()) {
          final LisinoprilRecordEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          final String _tmpMedicationName;
          if (_stmt.isNull(_columnIndexOfMedicationName)) {
            _tmpMedicationName = null;
          } else {
            _tmpMedicationName = _stmt.getText(_columnIndexOfMedicationName);
          }
          final String _tmpMedicationStatus;
          if (_stmt.isNull(_columnIndexOfMedicationStatus)) {
            _tmpMedicationStatus = null;
          } else {
            _tmpMedicationStatus = _stmt.getText(_columnIndexOfMedicationStatus);
          }
          final Double _tmpDoseValue;
          if (_stmt.isNull(_columnIndexOfDoseValue)) {
            _tmpDoseValue = null;
          } else {
            _tmpDoseValue = _stmt.getDouble(_columnIndexOfDoseValue);
          }
          final String _tmpDoseUnit;
          if (_stmt.isNull(_columnIndexOfDoseUnit)) {
            _tmpDoseUnit = null;
          } else {
            _tmpDoseUnit = _stmt.getText(_columnIndexOfDoseUnit);
          }
          final Integer _tmpSystolic;
          if (_stmt.isNull(_columnIndexOfSystolic)) {
            _tmpSystolic = null;
          } else {
            _tmpSystolic = (int) (_stmt.getLong(_columnIndexOfSystolic));
          }
          final Integer _tmpDiastolic;
          if (_stmt.isNull(_columnIndexOfDiastolic)) {
            _tmpDiastolic = null;
          } else {
            _tmpDiastolic = (int) (_stmt.getLong(_columnIndexOfDiastolic));
          }
          final Integer _tmpPulse;
          if (_stmt.isNull(_columnIndexOfPulse)) {
            _tmpPulse = null;
          } else {
            _tmpPulse = (int) (_stmt.getLong(_columnIndexOfPulse));
          }
          final String _tmpHealthyTagsJson;
          if (_stmt.isNull(_columnIndexOfHealthyTagsJson)) {
            _tmpHealthyTagsJson = null;
          } else {
            _tmpHealthyTagsJson = _stmt.getText(_columnIndexOfHealthyTagsJson);
          }
          final String _tmpUnhealthyTagsJson;
          if (_stmt.isNull(_columnIndexOfUnhealthyTagsJson)) {
            _tmpUnhealthyTagsJson = null;
          } else {
            _tmpUnhealthyTagsJson = _stmt.getText(_columnIndexOfUnhealthyTagsJson);
          }
          final String _tmpSymptomTagsJson;
          if (_stmt.isNull(_columnIndexOfSymptomTagsJson)) {
            _tmpSymptomTagsJson = null;
          } else {
            _tmpSymptomTagsJson = _stmt.getText(_columnIndexOfSymptomTagsJson);
          }
          final String _tmpOtherMedicationTagsJson;
          if (_stmt.isNull(_columnIndexOfOtherMedicationTagsJson)) {
            _tmpOtherMedicationTagsJson = null;
          } else {
            _tmpOtherMedicationTagsJson = _stmt.getText(_columnIndexOfOtherMedicationTagsJson);
          }
          final String _tmpSideEffectTagsJson;
          if (_stmt.isNull(_columnIndexOfSideEffectTagsJson)) {
            _tmpSideEffectTagsJson = null;
          } else {
            _tmpSideEffectTagsJson = _stmt.getText(_columnIndexOfSideEffectTagsJson);
          }
          final String _tmpCustomTagsJson;
          if (_stmt.isNull(_columnIndexOfCustomTagsJson)) {
            _tmpCustomTagsJson = null;
          } else {
            _tmpCustomTagsJson = _stmt.getText(_columnIndexOfCustomTagsJson);
          }
          final String _tmpNote;
          if (_stmt.isNull(_columnIndexOfNote)) {
            _tmpNote = null;
          } else {
            _tmpNote = _stmt.getText(_columnIndexOfNote);
          }
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          final long _tmpUpdatedAt;
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt);
          _item = new LisinoprilRecordEntity(_tmpId,_tmpTimestamp,_tmpMedicationName,_tmpMedicationStatus,_tmpDoseValue,_tmpDoseUnit,_tmpSystolic,_tmpDiastolic,_tmpPulse,_tmpHealthyTagsJson,_tmpUnhealthyTagsJson,_tmpSymptomTagsJson,_tmpOtherMedicationTagsJson,_tmpSideEffectTagsJson,_tmpCustomTagsJson,_tmpNote,_tmpCreatedAt,_tmpUpdatedAt);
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
    final String _sql = "DELETE FROM lisinopril_records WHERE id = ?";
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

  @Override
  public Object clear(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM lisinopril_records";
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
