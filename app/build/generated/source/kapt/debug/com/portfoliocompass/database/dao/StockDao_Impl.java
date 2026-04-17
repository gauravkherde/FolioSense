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
import com.portfoliocompass.database.entity.StockEntity;
import java.lang.Class;
import java.lang.Double;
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
public final class StockDao_Impl implements StockDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<StockEntity> __insertionAdapterOfStockEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteStocksForUpload;

  public StockDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfStockEntity = new EntityInsertionAdapter<StockEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `portfolio_stocks` (`id`,`uploadId`,`ticker`,`isin`,`sector`,`quantity`,`avgPrice`,`currentPrice`,`currentValue`,`investedValue`,`gainPct`,`unrealizedPnl`,`rsi`,`signal`,`quantityLongTerm`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final StockEntity entity) {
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
        if (entity.getTicker() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getTicker());
        }
        if (entity.getIsin() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getIsin());
        }
        if (entity.getSector() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getSector());
        }
        statement.bindDouble(6, entity.getQuantity());
        statement.bindDouble(7, entity.getAvgPrice());
        statement.bindDouble(8, entity.getCurrentPrice());
        statement.bindDouble(9, entity.getCurrentValue());
        statement.bindDouble(10, entity.getInvestedValue());
        statement.bindDouble(11, entity.getGainPct());
        statement.bindDouble(12, entity.getUnrealizedPnl());
        if (entity.getRsi() == null) {
          statement.bindNull(13);
        } else {
          statement.bindDouble(13, entity.getRsi());
        }
        if (entity.getSignal() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getSignal());
        }
        statement.bindDouble(15, entity.getQuantityLongTerm());
      }
    };
    this.__preparedStmtOfDeleteStocksForUpload = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM portfolio_stocks WHERE uploadId = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertStocks(final List<StockEntity> stocks,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfStockEntity.insert(stocks);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteStocksForUpload(final String uploadId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteStocksForUpload.acquire();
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
          __preparedStmtOfDeleteStocksForUpload.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getStocksForUpload(final String uploadId,
      final Continuation<? super List<StockEntity>> $completion) {
    final String _sql = "SELECT * FROM portfolio_stocks WHERE uploadId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (uploadId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uploadId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<StockEntity>>() {
      @Override
      @NonNull
      public List<StockEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUploadId = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfIsin = CursorUtil.getColumnIndexOrThrow(_cursor, "isin");
          final int _cursorIndexOfSector = CursorUtil.getColumnIndexOrThrow(_cursor, "sector");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final int _cursorIndexOfAvgPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "avgPrice");
          final int _cursorIndexOfCurrentPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPrice");
          final int _cursorIndexOfCurrentValue = CursorUtil.getColumnIndexOrThrow(_cursor, "currentValue");
          final int _cursorIndexOfInvestedValue = CursorUtil.getColumnIndexOrThrow(_cursor, "investedValue");
          final int _cursorIndexOfGainPct = CursorUtil.getColumnIndexOrThrow(_cursor, "gainPct");
          final int _cursorIndexOfUnrealizedPnl = CursorUtil.getColumnIndexOrThrow(_cursor, "unrealizedPnl");
          final int _cursorIndexOfRsi = CursorUtil.getColumnIndexOrThrow(_cursor, "rsi");
          final int _cursorIndexOfSignal = CursorUtil.getColumnIndexOrThrow(_cursor, "signal");
          final int _cursorIndexOfQuantityLongTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "quantityLongTerm");
          final List<StockEntity> _result = new ArrayList<StockEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final StockEntity _item;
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
            final String _tmpTicker;
            if (_cursor.isNull(_cursorIndexOfTicker)) {
              _tmpTicker = null;
            } else {
              _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            }
            final String _tmpIsin;
            if (_cursor.isNull(_cursorIndexOfIsin)) {
              _tmpIsin = null;
            } else {
              _tmpIsin = _cursor.getString(_cursorIndexOfIsin);
            }
            final String _tmpSector;
            if (_cursor.isNull(_cursorIndexOfSector)) {
              _tmpSector = null;
            } else {
              _tmpSector = _cursor.getString(_cursorIndexOfSector);
            }
            final double _tmpQuantity;
            _tmpQuantity = _cursor.getDouble(_cursorIndexOfQuantity);
            final double _tmpAvgPrice;
            _tmpAvgPrice = _cursor.getDouble(_cursorIndexOfAvgPrice);
            final double _tmpCurrentPrice;
            _tmpCurrentPrice = _cursor.getDouble(_cursorIndexOfCurrentPrice);
            final double _tmpCurrentValue;
            _tmpCurrentValue = _cursor.getDouble(_cursorIndexOfCurrentValue);
            final double _tmpInvestedValue;
            _tmpInvestedValue = _cursor.getDouble(_cursorIndexOfInvestedValue);
            final double _tmpGainPct;
            _tmpGainPct = _cursor.getDouble(_cursorIndexOfGainPct);
            final double _tmpUnrealizedPnl;
            _tmpUnrealizedPnl = _cursor.getDouble(_cursorIndexOfUnrealizedPnl);
            final Double _tmpRsi;
            if (_cursor.isNull(_cursorIndexOfRsi)) {
              _tmpRsi = null;
            } else {
              _tmpRsi = _cursor.getDouble(_cursorIndexOfRsi);
            }
            final String _tmpSignal;
            if (_cursor.isNull(_cursorIndexOfSignal)) {
              _tmpSignal = null;
            } else {
              _tmpSignal = _cursor.getString(_cursorIndexOfSignal);
            }
            final double _tmpQuantityLongTerm;
            _tmpQuantityLongTerm = _cursor.getDouble(_cursorIndexOfQuantityLongTerm);
            _item = new StockEntity(_tmpId,_tmpUploadId,_tmpTicker,_tmpIsin,_tmpSector,_tmpQuantity,_tmpAvgPrice,_tmpCurrentPrice,_tmpCurrentValue,_tmpInvestedValue,_tmpGainPct,_tmpUnrealizedPnl,_tmpRsi,_tmpSignal,_tmpQuantityLongTerm);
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
