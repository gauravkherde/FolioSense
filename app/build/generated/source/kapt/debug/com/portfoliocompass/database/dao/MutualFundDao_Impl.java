package com.portfoliocompass.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.portfoliocompass.database.entity.MutualFundEntity;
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
public final class MutualFundDao_Impl implements MutualFundDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MutualFundEntity> __insertionAdapterOfMutualFundEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteMFsForUpload;

  public MutualFundDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMutualFundEntity = new EntityInsertionAdapter<MutualFundEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `portfolio_mf` (`id`,`uploadId`,`fundName`,`isin`,`instrumentType`,`quantity`,`avgPrice`,`currentNav`,`currentValue`,`investedValue`,`gainPct`,`unrealizedPnl`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MutualFundEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getUploadId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getUploadId());
        }
        if (entity.getFundName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getFundName());
        }
        if (entity.getIsin() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getIsin());
        }
        if (entity.getInstrumentType() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getInstrumentType());
        }
        statement.bindDouble(6, entity.getQuantity());
        statement.bindDouble(7, entity.getAvgPrice());
        statement.bindDouble(8, entity.getCurrentNav());
        statement.bindDouble(9, entity.getCurrentValue());
        statement.bindDouble(10, entity.getInvestedValue());
        statement.bindDouble(11, entity.getGainPct());
        statement.bindDouble(12, entity.getUnrealizedPnl());
      }
    };
    this.__preparedStmtOfDeleteMFsForUpload = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM portfolio_mf WHERE uploadId = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertMFs(final List<MutualFundEntity> mfs,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfMutualFundEntity.insert(mfs);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteMFsForUpload(final String uploadId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteMFsForUpload.acquire();
        int _argIndex = 1;
        if (uploadId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, uploadId);
        }
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteMFsForUpload.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getMFsForUpload(final String uploadId,
      final Continuation<? super List<MutualFundEntity>> $completion) {
    final String _sql = "SELECT * FROM portfolio_mf WHERE uploadId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (uploadId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uploadId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<MutualFundEntity>>() {
      @Override
      @NonNull
      public List<MutualFundEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUploadId = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadId");
          final int _cursorIndexOfFundName = CursorUtil.getColumnIndexOrThrow(_cursor, "fundName");
          final int _cursorIndexOfIsin = CursorUtil.getColumnIndexOrThrow(_cursor, "isin");
          final int _cursorIndexOfInstrumentType = CursorUtil.getColumnIndexOrThrow(_cursor, "instrumentType");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final int _cursorIndexOfAvgPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "avgPrice");
          final int _cursorIndexOfCurrentNav = CursorUtil.getColumnIndexOrThrow(_cursor, "currentNav");
          final int _cursorIndexOfCurrentValue = CursorUtil.getColumnIndexOrThrow(_cursor, "currentValue");
          final int _cursorIndexOfInvestedValue = CursorUtil.getColumnIndexOrThrow(_cursor, "investedValue");
          final int _cursorIndexOfGainPct = CursorUtil.getColumnIndexOrThrow(_cursor, "gainPct");
          final int _cursorIndexOfUnrealizedPnl = CursorUtil.getColumnIndexOrThrow(_cursor, "unrealizedPnl");
          final List<MutualFundEntity> _result = new ArrayList<MutualFundEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MutualFundEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpUploadId;
            if (_cursor.isNull(_cursorIndexOfUploadId)) {
              _tmpUploadId = null;
            } else {
              _tmpUploadId = _cursor.getString(_cursorIndexOfUploadId);
            }
            final String _tmpFundName;
            if (_cursor.isNull(_cursorIndexOfFundName)) {
              _tmpFundName = null;
            } else {
              _tmpFundName = _cursor.getString(_cursorIndexOfFundName);
            }
            final String _tmpIsin;
            if (_cursor.isNull(_cursorIndexOfIsin)) {
              _tmpIsin = null;
            } else {
              _tmpIsin = _cursor.getString(_cursorIndexOfIsin);
            }
            final String _tmpInstrumentType;
            if (_cursor.isNull(_cursorIndexOfInstrumentType)) {
              _tmpInstrumentType = null;
            } else {
              _tmpInstrumentType = _cursor.getString(_cursorIndexOfInstrumentType);
            }
            final double _tmpQuantity;
            _tmpQuantity = _cursor.getDouble(_cursorIndexOfQuantity);
            final double _tmpAvgPrice;
            _tmpAvgPrice = _cursor.getDouble(_cursorIndexOfAvgPrice);
            final double _tmpCurrentNav;
            _tmpCurrentNav = _cursor.getDouble(_cursorIndexOfCurrentNav);
            final double _tmpCurrentValue;
            _tmpCurrentValue = _cursor.getDouble(_cursorIndexOfCurrentValue);
            final double _tmpInvestedValue;
            _tmpInvestedValue = _cursor.getDouble(_cursorIndexOfInvestedValue);
            final double _tmpGainPct;
            _tmpGainPct = _cursor.getDouble(_cursorIndexOfGainPct);
            final double _tmpUnrealizedPnl;
            _tmpUnrealizedPnl = _cursor.getDouble(_cursorIndexOfUnrealizedPnl);
            _item = new MutualFundEntity(_tmpId,_tmpUploadId,_tmpFundName,_tmpIsin,_tmpInstrumentType,_tmpQuantity,_tmpAvgPrice,_tmpCurrentNav,_tmpCurrentValue,_tmpInvestedValue,_tmpGainPct,_tmpUnrealizedPnl);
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
