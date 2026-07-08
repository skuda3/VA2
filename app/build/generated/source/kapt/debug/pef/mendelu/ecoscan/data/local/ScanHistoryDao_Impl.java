package pef.mendelu.ecoscan.data.local;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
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
public final class ScanHistoryDao_Impl implements ScanHistoryDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<ScanHistoryEntity> __insertAdapterOfScanHistoryEntity;

  public ScanHistoryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfScanHistoryEntity = new EntityInsertAdapter<ScanHistoryEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `scan_history` (`id`,`label`,`binType`,`colorHex`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final ScanHistoryEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getLabel() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getLabel());
        }
        if (entity.getBinType() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getBinType());
        }
        if (entity.getColorHex() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getColorHex());
        }
        statement.bindLong(5, entity.getTimestamp());
      }
    };
  }

  @Override
  public Object insertScan(final ScanHistoryEntity scan,
      final Continuation<? super Unit> $completion) {
    if (scan == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfScanHistoryEntity.insert(_connection, scan);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<ScanHistoryEntity>> getAllScans() {
    final String _sql = "SELECT * FROM scan_history ORDER BY timestamp DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"scan_history"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfLabel = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "label");
        final int _columnIndexOfBinType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "binType");
        final int _columnIndexOfColorHex = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "colorHex");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final List<ScanHistoryEntity> _result = new ArrayList<ScanHistoryEntity>();
        while (_stmt.step()) {
          final ScanHistoryEntity _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpLabel;
          if (_stmt.isNull(_columnIndexOfLabel)) {
            _tmpLabel = null;
          } else {
            _tmpLabel = _stmt.getText(_columnIndexOfLabel);
          }
          final String _tmpBinType;
          if (_stmt.isNull(_columnIndexOfBinType)) {
            _tmpBinType = null;
          } else {
            _tmpBinType = _stmt.getText(_columnIndexOfBinType);
          }
          final String _tmpColorHex;
          if (_stmt.isNull(_columnIndexOfColorHex)) {
            _tmpColorHex = null;
          } else {
            _tmpColorHex = _stmt.getText(_columnIndexOfColorHex);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          _item = new ScanHistoryEntity(_tmpId,_tmpLabel,_tmpBinType,_tmpColorHex,_tmpTimestamp);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<Integer> getScanCount() {
    final String _sql = "SELECT COUNT(*) FROM scan_history";
    return FlowUtil.createFlow(__db, false, new String[] {"scan_history"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object clearHistory(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM scan_history";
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
