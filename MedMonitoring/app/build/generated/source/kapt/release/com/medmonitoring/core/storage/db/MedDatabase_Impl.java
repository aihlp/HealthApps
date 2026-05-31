package com.medmonitoring.core.storage.db;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class MedDatabase_Impl extends MedDatabase {
  private volatile RawEventDao _rawEventDao;

  private volatile LisinoprilRecordDao _lisinoprilRecordDao;

  private volatile CustomTagDao _customTagDao;

  private volatile ReminderDao _reminderDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(2, "7cc8bd69e2328296ee3e000c86be96cf", "430946f9af67df1bec650e41d2c329ec") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `raw_events` (`id` TEXT NOT NULL, `sourceType` TEXT NOT NULL, `payloadJson` TEXT NOT NULL, `capturedAt` INTEGER NOT NULL, `sourceTimestamp` INTEGER, `schemaVersion` INTEGER NOT NULL, `error` TEXT, `processed` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `lisinopril_records` (`id` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `medicationName` TEXT NOT NULL, `medicationStatus` TEXT NOT NULL, `doseValue` REAL, `doseUnit` TEXT NOT NULL, `systolic` INTEGER, `diastolic` INTEGER, `pulse` INTEGER, `healthyTagsJson` TEXT NOT NULL, `unhealthyTagsJson` TEXT NOT NULL, `symptomTagsJson` TEXT NOT NULL, `otherMedicationTagsJson` TEXT NOT NULL, `sideEffectTagsJson` TEXT NOT NULL, `customTagsJson` TEXT NOT NULL, `note` TEXT, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `custom_tags` (`id` TEXT NOT NULL, `groupId` TEXT NOT NULL, `label` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `reminders` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `label` TEXT NOT NULL, `hour` INTEGER NOT NULL, `minute` INTEGER NOT NULL, `repeat` TEXT NOT NULL, `enabled` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7cc8bd69e2328296ee3e000c86be96cf')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `raw_events`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `lisinopril_records`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `custom_tags`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `reminders`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
        internalInitInvalidationTracker(connection);
      }

      @Override
      public void onPreMigrate(@NonNull final SQLiteConnection connection) {
        DBUtil.dropFtsSyncTriggers(connection);
      }

      @Override
      public void onPostMigrate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      @NonNull
      public RoomOpenDelegate.ValidationResult onValidateSchema(
          @NonNull final SQLiteConnection connection) {
        final Map<String, TableInfo.Column> _columnsRawEvents = new HashMap<String, TableInfo.Column>(8);
        _columnsRawEvents.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRawEvents.put("sourceType", new TableInfo.Column("sourceType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRawEvents.put("payloadJson", new TableInfo.Column("payloadJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRawEvents.put("capturedAt", new TableInfo.Column("capturedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRawEvents.put("sourceTimestamp", new TableInfo.Column("sourceTimestamp", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRawEvents.put("schemaVersion", new TableInfo.Column("schemaVersion", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRawEvents.put("error", new TableInfo.Column("error", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRawEvents.put("processed", new TableInfo.Column("processed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysRawEvents = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesRawEvents = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoRawEvents = new TableInfo("raw_events", _columnsRawEvents, _foreignKeysRawEvents, _indicesRawEvents);
        final TableInfo _existingRawEvents = TableInfo.read(connection, "raw_events");
        if (!_infoRawEvents.equals(_existingRawEvents)) {
          return new RoomOpenDelegate.ValidationResult(false, "raw_events(com.medmonitoring.core.storage.entity.RawEventEntity).\n"
                  + " Expected:\n" + _infoRawEvents + "\n"
                  + " Found:\n" + _existingRawEvents);
        }
        final Map<String, TableInfo.Column> _columnsLisinoprilRecords = new HashMap<String, TableInfo.Column>(18);
        _columnsLisinoprilRecords.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("medicationName", new TableInfo.Column("medicationName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("medicationStatus", new TableInfo.Column("medicationStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("doseValue", new TableInfo.Column("doseValue", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("doseUnit", new TableInfo.Column("doseUnit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("systolic", new TableInfo.Column("systolic", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("diastolic", new TableInfo.Column("diastolic", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("pulse", new TableInfo.Column("pulse", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("healthyTagsJson", new TableInfo.Column("healthyTagsJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("unhealthyTagsJson", new TableInfo.Column("unhealthyTagsJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("symptomTagsJson", new TableInfo.Column("symptomTagsJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("otherMedicationTagsJson", new TableInfo.Column("otherMedicationTagsJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("sideEffectTagsJson", new TableInfo.Column("sideEffectTagsJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("customTagsJson", new TableInfo.Column("customTagsJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("note", new TableInfo.Column("note", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLisinoprilRecords.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysLisinoprilRecords = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesLisinoprilRecords = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLisinoprilRecords = new TableInfo("lisinopril_records", _columnsLisinoprilRecords, _foreignKeysLisinoprilRecords, _indicesLisinoprilRecords);
        final TableInfo _existingLisinoprilRecords = TableInfo.read(connection, "lisinopril_records");
        if (!_infoLisinoprilRecords.equals(_existingLisinoprilRecords)) {
          return new RoomOpenDelegate.ValidationResult(false, "lisinopril_records(com.medmonitoring.core.storage.entity.LisinoprilRecordEntity).\n"
                  + " Expected:\n" + _infoLisinoprilRecords + "\n"
                  + " Found:\n" + _existingLisinoprilRecords);
        }
        final Map<String, TableInfo.Column> _columnsCustomTags = new HashMap<String, TableInfo.Column>(4);
        _columnsCustomTags.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomTags.put("groupId", new TableInfo.Column("groupId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomTags.put("label", new TableInfo.Column("label", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomTags.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysCustomTags = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesCustomTags = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCustomTags = new TableInfo("custom_tags", _columnsCustomTags, _foreignKeysCustomTags, _indicesCustomTags);
        final TableInfo _existingCustomTags = TableInfo.read(connection, "custom_tags");
        if (!_infoCustomTags.equals(_existingCustomTags)) {
          return new RoomOpenDelegate.ValidationResult(false, "custom_tags(com.medmonitoring.core.storage.entity.CustomTagEntity).\n"
                  + " Expected:\n" + _infoCustomTags + "\n"
                  + " Found:\n" + _existingCustomTags);
        }
        final Map<String, TableInfo.Column> _columnsReminders = new HashMap<String, TableInfo.Column>(7);
        _columnsReminders.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReminders.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReminders.put("label", new TableInfo.Column("label", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReminders.put("hour", new TableInfo.Column("hour", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReminders.put("minute", new TableInfo.Column("minute", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReminders.put("repeat", new TableInfo.Column("repeat", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReminders.put("enabled", new TableInfo.Column("enabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysReminders = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesReminders = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoReminders = new TableInfo("reminders", _columnsReminders, _foreignKeysReminders, _indicesReminders);
        final TableInfo _existingReminders = TableInfo.read(connection, "reminders");
        if (!_infoReminders.equals(_existingReminders)) {
          return new RoomOpenDelegate.ValidationResult(false, "reminders(com.medmonitoring.core.storage.entity.ReminderEntity).\n"
                  + " Expected:\n" + _infoReminders + "\n"
                  + " Found:\n" + _existingReminders);
        }
        return new RoomOpenDelegate.ValidationResult(true, null);
      }
    };
    return _openDelegate;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "raw_events", "lisinopril_records", "custom_tags", "reminders");
  }

  @Override
  public void clearAllTables() {
    super.performClear(false, "raw_events", "lisinopril_records", "custom_tags", "reminders");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(RawEventDao.class, RawEventDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(LisinoprilRecordDao.class, LisinoprilRecordDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CustomTagDao.class, CustomTagDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ReminderDao.class, ReminderDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public RawEventDao rawEventDao() {
    if (_rawEventDao != null) {
      return _rawEventDao;
    } else {
      synchronized(this) {
        if(_rawEventDao == null) {
          _rawEventDao = new RawEventDao_Impl(this);
        }
        return _rawEventDao;
      }
    }
  }

  @Override
  public LisinoprilRecordDao lisinoprilRecordDao() {
    if (_lisinoprilRecordDao != null) {
      return _lisinoprilRecordDao;
    } else {
      synchronized(this) {
        if(_lisinoprilRecordDao == null) {
          _lisinoprilRecordDao = new LisinoprilRecordDao_Impl(this);
        }
        return _lisinoprilRecordDao;
      }
    }
  }

  @Override
  public CustomTagDao customTagDao() {
    if (_customTagDao != null) {
      return _customTagDao;
    } else {
      synchronized(this) {
        if(_customTagDao == null) {
          _customTagDao = new CustomTagDao_Impl(this);
        }
        return _customTagDao;
      }
    }
  }

  @Override
  public ReminderDao reminderDao() {
    if (_reminderDao != null) {
      return _reminderDao;
    } else {
      synchronized(this) {
        if(_reminderDao == null) {
          _reminderDao = new ReminderDao_Impl(this);
        }
        return _reminderDao;
      }
    }
  }
}
