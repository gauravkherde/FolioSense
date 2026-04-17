package com.portfoliocompass.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.portfoliocompass.database.entity.PortfolioUploadEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PortfolioUploadDao_Impl implements PortfolioUploadDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PortfolioUploadEntity> __insertionAdapterOfPortfolioUploadEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteUpload;

  public PortfolioUploadDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPortfolioUploadEntity = new EntityInsertionAdapter<PortfolioUploadEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `portfolio_uploads` (`id`,`userId`,`filename`,`uploadedAt`,`netWorth`,`totalInvested`,`totalPnl`,`totalPnlPct`,`diversificationScore`,`summaryJson`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PortfolioUploadEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getUserId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getUserId());
        }
        if (entity.getFilename() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getFilename());
        }
        if (entity.getUploadedAt() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getUploadedAt());
        }
        statement.bindDouble(5, entity.getNetWorth());
        statement.bindDouble(6, entity.getTotalInvested());
        statement.bindDouble(7, entity.getTotalPnl());
        statement.bindDouble(8, entity.getTotalPnlPct());
        statement.bindDouble(9, entity.getDiversificationScore());
        if (entity.getSummaryJson() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getSummaryJson());
        }
      }
    };
    this.__preparedStmtOfDeleteUpload = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM portfolio_uploads WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertUpload(final PortfolioUploadEntity upload,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPortfolioUploadEntity.insert(upload);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertUploads(final List<PortfolioUploadEntity> uploads,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPortfolioUploadEntity.insert(uploads);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteUpload(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteUpload.acquire();
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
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
          __preparedStmtOfDeleteUpload.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PortfolioUploadEntity>> getAllUploads() {
    final String _sql = "SELECT * FROM portfolio_uploads ORDER BY uploadedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"portfolio_uploads"}, new Callable<List<PortfolioUploadEntity>>() {
      @Override
      @NonNull
      public List<PortfolioUploadEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfFilename = CursorUtil.getColumnIndexOrThrow(_cursor, "filename");
          final int _cursorIndexOfUploadedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadedAt");
          final int _cursorIndexOfNetWorth = CursorUtil.getColumnIndexOrThrow(_cursor, "netWorth");
          final int _cursorIndexOfTotalInvested = CursorUtil.getColumnIndexOrThrow(_cursor, "totalInvested");
          final int _cursorIndexOfTotalPnl = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPnl");
          final int _cursorIndexOfTotalPnlPct = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPnlPct");
          final int _cursorIndexOfDiversificationScore = CursorUtil.getColumnIndexOrThrow(_cursor, "diversificationScore");
          final int _cursorIndexOfSummaryJson = CursorUtil.getColumnIndexOrThrow(_cursor, "summaryJson");
          final List<PortfolioUploadEntity> _result = new ArrayList<PortfolioUploadEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PortfolioUploadEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpFilename;
            if (_cursor.isNull(_cursorIndexOfFilename)) {
              _tmpFilename = null;
            } else {
              _tmpFilename = _cursor.getString(_cursorIndexOfFilename);
            }
            final String _tmpUploadedAt;
            if (_cursor.isNull(_cursorIndexOfUploadedAt)) {
              _tmpUploadedAt = null;
            } else {
              _tmpUploadedAt = _cursor.getString(_cursorIndexOfUploadedAt);
            }
            final double _tmpNetWorth;
            _tmpNetWorth = _cursor.getDouble(_cursorIndexOfNetWorth);
            final double _tmpTotalInvested;
            _tmpTotalInvested = _cursor.getDouble(_cursorIndexOfTotalInvested);
            final double _tmpTotalPnl;
            _tmpTotalPnl = _cursor.getDouble(_cursorIndexOfTotalPnl);
            final double _tmpTotalPnlPct;
            _tmpTotalPnlPct = _cursor.getDouble(_cursorIndexOfTotalPnlPct);
            final double _tmpDiversificationScore;
            _tmpDiversificationScore = _cursor.getDouble(_cursorIndexOfDiversificationScore);
            final String _tmpSummaryJson;
            if (_cursor.isNull(_cursorIndexOfSummaryJson)) {
              _tmpSummaryJson = null;
            } else {
              _tmpSummaryJson = _cursor.getString(_cursorIndexOfSummaryJson);
            }
            _item = new PortfolioUploadEntity(_tmpId,_tmpUserId,_tmpFilename,_tmpUploadedAt,_tmpNetWorth,_tmpTotalInvested,_tmpTotalPnl,_tmpTotalPnlPct,_tmpDiversificationScore,_tmpSummaryJson);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getUploadById(final String id,
      final Continuation<? super PortfolioUploadEntity> $completion) {
    final String _sql = "SELECT * FROM portfolio_uploads WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PortfolioUploadEntity>() {
      @Override
      @Nullable
      public PortfolioUploadEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfFilename = CursorUtil.getColumnIndexOrThrow(_cursor, "filename");
          final int _cursorIndexOfUploadedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadedAt");
          final int _cursorIndexOfNetWorth = CursorUtil.getColumnIndexOrThrow(_cursor, "netWorth");
          final int _cursorIndexOfTotalInvested = CursorUtil.getColumnIndexOrThrow(_cursor, "totalInvested");
          final int _cursorIndexOfTotalPnl = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPnl");
          final int _cursorIndexOfTotalPnlPct = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPnlPct");
          final int _cursorIndexOfDiversificationScore = CursorUtil.getColumnIndexOrThrow(_cursor, "diversificationScore");
          final int _cursorIndexOfSummaryJson = CursorUtil.getColumnIndexOrThrow(_cursor, "summaryJson");
          final PortfolioUploadEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpFilename;
            if (_cursor.isNull(_cursorIndexOfFilename)) {
              _tmpFilename = null;
            } else {
              _tmpFilename = _cursor.getString(_cursorIndexOfFilename);
            }
            final String _tmpUploadedAt;
            if (_cursor.isNull(_cursorIndexOfUploadedAt)) {
              _tmpUploadedAt = null;
            } else {
              _tmpUploadedAt = _cursor.getString(_cursorIndexOfUploadedAt);
            }
            final double _tmpNetWorth;
            _tmpNetWorth = _cursor.getDouble(_cursorIndexOfNetWorth);
            final double _tmpTotalInvested;
            _tmpTotalInvested = _cursor.getDouble(_cursorIndexOfTotalInvested);
            final double _tmpTotalPnl;
            _tmpTotalPnl = _cursor.getDouble(_cursorIndexOfTotalPnl);
            final double _tmpTotalPnlPct;
            _tmpTotalPnlPct = _cursor.getDouble(_cursorIndexOfTotalPnlPct);
            final double _tmpDiversificationScore;
            _tmpDiversificationScore = _cursor.getDouble(_cursorIndexOfDiversificationScore);
            final String _tmpSummaryJson;
            if (_cursor.isNull(_cursorIndexOfSummaryJson)) {
              _tmpSummaryJson = null;
            } else {
              _tmpSummaryJson = _cursor.getString(_cursorIndexOfSummaryJson);
            }
            _result = new PortfolioUploadEntity(_tmpId,_tmpUserId,_tmpFilename,_tmpUploadedAt,_tmpNetWorth,_tmpTotalInvested,_tmpTotalPnl,_tmpTotalPnlPct,_tmpDiversificationScore,_tmpSummaryJson);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object count(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM portfolio_uploads";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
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
