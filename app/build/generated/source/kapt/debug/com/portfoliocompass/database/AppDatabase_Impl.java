package com.portfoliocompass.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.portfoliocompass.database.dao.MutualFundDao;
import com.portfoliocompass.database.dao.MutualFundDao_Impl;
import com.portfoliocompass.database.dao.PortfolioUploadDao;
import com.portfoliocompass.database.dao.PortfolioUploadDao_Impl;
import com.portfoliocompass.database.dao.PriceCacheDao;
import com.portfoliocompass.database.dao.PriceCacheDao_Impl;
import com.portfoliocompass.database.dao.StockDao;
import com.portfoliocompass.database.dao.StockDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile PortfolioUploadDao _portfolioUploadDao;

  private volatile StockDao _stockDao;

  private volatile MutualFundDao _mutualFundDao;

  private volatile PriceCacheDao _priceCacheDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `portfolio_uploads` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `filename` TEXT NOT NULL, `uploadedAt` TEXT NOT NULL, `netWorth` REAL NOT NULL, `totalInvested` REAL NOT NULL, `totalPnl` REAL NOT NULL, `totalPnlPct` REAL NOT NULL, `diversificationScore` REAL NOT NULL, `summaryJson` TEXT, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `portfolio_stocks` (`id` TEXT NOT NULL, `uploadId` TEXT NOT NULL, `ticker` TEXT NOT NULL, `isin` TEXT, `sector` TEXT, `quantity` REAL NOT NULL, `avgPrice` REAL NOT NULL, `currentPrice` REAL NOT NULL, `currentValue` REAL NOT NULL, `investedValue` REAL NOT NULL, `gainPct` REAL NOT NULL, `unrealizedPnl` REAL NOT NULL, `rsi` REAL, `signal` TEXT NOT NULL, `quantityLongTerm` REAL NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`uploadId`) REFERENCES `portfolio_uploads`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_portfolio_stocks_uploadId` ON `portfolio_stocks` (`uploadId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `portfolio_mf` (`id` TEXT NOT NULL, `uploadId` TEXT NOT NULL, `fundName` TEXT NOT NULL, `isin` TEXT, `instrumentType` TEXT, `quantity` REAL NOT NULL, `avgPrice` REAL NOT NULL, `currentNav` REAL NOT NULL, `currentValue` REAL NOT NULL, `investedValue` REAL NOT NULL, `gainPct` REAL NOT NULL, `unrealizedPnl` REAL NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`uploadId`) REFERENCES `portfolio_uploads`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_portfolio_mf_uploadId` ON `portfolio_mf` (`uploadId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `price_cache` (`symbol` TEXT NOT NULL, `price` REAL NOT NULL, `previousClose` REAL NOT NULL, `changePct` REAL NOT NULL, `updatedAt` INTEGER NOT NULL, `source` TEXT NOT NULL, PRIMARY KEY(`symbol`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5a6d0250441b87cfc8c4754d94866e4a')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `portfolio_uploads`");
        db.execSQL("DROP TABLE IF EXISTS `portfolio_stocks`");
        db.execSQL("DROP TABLE IF EXISTS `portfolio_mf`");
        db.execSQL("DROP TABLE IF EXISTS `price_cache`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsPortfolioUploads = new HashMap<String, TableInfo.Column>(10);
        _columnsPortfolioUploads.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioUploads.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioUploads.put("filename", new TableInfo.Column("filename", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioUploads.put("uploadedAt", new TableInfo.Column("uploadedAt", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioUploads.put("netWorth", new TableInfo.Column("netWorth", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioUploads.put("totalInvested", new TableInfo.Column("totalInvested", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioUploads.put("totalPnl", new TableInfo.Column("totalPnl", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioUploads.put("totalPnlPct", new TableInfo.Column("totalPnlPct", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioUploads.put("diversificationScore", new TableInfo.Column("diversificationScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioUploads.put("summaryJson", new TableInfo.Column("summaryJson", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPortfolioUploads = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPortfolioUploads = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPortfolioUploads = new TableInfo("portfolio_uploads", _columnsPortfolioUploads, _foreignKeysPortfolioUploads, _indicesPortfolioUploads);
        final TableInfo _existingPortfolioUploads = TableInfo.read(db, "portfolio_uploads");
        if (!_infoPortfolioUploads.equals(_existingPortfolioUploads)) {
          return new RoomOpenHelper.ValidationResult(false, "portfolio_uploads(com.portfoliocompass.database.entity.PortfolioUploadEntity).\n"
                  + " Expected:\n" + _infoPortfolioUploads + "\n"
                  + " Found:\n" + _existingPortfolioUploads);
        }
        final HashMap<String, TableInfo.Column> _columnsPortfolioStocks = new HashMap<String, TableInfo.Column>(15);
        _columnsPortfolioStocks.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("uploadId", new TableInfo.Column("uploadId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("ticker", new TableInfo.Column("ticker", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("isin", new TableInfo.Column("isin", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("sector", new TableInfo.Column("sector", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("quantity", new TableInfo.Column("quantity", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("avgPrice", new TableInfo.Column("avgPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("currentPrice", new TableInfo.Column("currentPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("currentValue", new TableInfo.Column("currentValue", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("investedValue", new TableInfo.Column("investedValue", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("gainPct", new TableInfo.Column("gainPct", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("unrealizedPnl", new TableInfo.Column("unrealizedPnl", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("rsi", new TableInfo.Column("rsi", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("signal", new TableInfo.Column("signal", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioStocks.put("quantityLongTerm", new TableInfo.Column("quantityLongTerm", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPortfolioStocks = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysPortfolioStocks.add(new TableInfo.ForeignKey("portfolio_uploads", "CASCADE", "NO ACTION", Arrays.asList("uploadId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPortfolioStocks = new HashSet<TableInfo.Index>(1);
        _indicesPortfolioStocks.add(new TableInfo.Index("index_portfolio_stocks_uploadId", false, Arrays.asList("uploadId"), Arrays.asList("ASC")));
        final TableInfo _infoPortfolioStocks = new TableInfo("portfolio_stocks", _columnsPortfolioStocks, _foreignKeysPortfolioStocks, _indicesPortfolioStocks);
        final TableInfo _existingPortfolioStocks = TableInfo.read(db, "portfolio_stocks");
        if (!_infoPortfolioStocks.equals(_existingPortfolioStocks)) {
          return new RoomOpenHelper.ValidationResult(false, "portfolio_stocks(com.portfoliocompass.database.entity.StockEntity).\n"
                  + " Expected:\n" + _infoPortfolioStocks + "\n"
                  + " Found:\n" + _existingPortfolioStocks);
        }
        final HashMap<String, TableInfo.Column> _columnsPortfolioMf = new HashMap<String, TableInfo.Column>(12);
        _columnsPortfolioMf.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioMf.put("uploadId", new TableInfo.Column("uploadId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioMf.put("fundName", new TableInfo.Column("fundName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioMf.put("isin", new TableInfo.Column("isin", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioMf.put("instrumentType", new TableInfo.Column("instrumentType", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioMf.put("quantity", new TableInfo.Column("quantity", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioMf.put("avgPrice", new TableInfo.Column("avgPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioMf.put("currentNav", new TableInfo.Column("currentNav", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioMf.put("currentValue", new TableInfo.Column("currentValue", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioMf.put("investedValue", new TableInfo.Column("investedValue", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioMf.put("gainPct", new TableInfo.Column("gainPct", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioMf.put("unrealizedPnl", new TableInfo.Column("unrealizedPnl", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPortfolioMf = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysPortfolioMf.add(new TableInfo.ForeignKey("portfolio_uploads", "CASCADE", "NO ACTION", Arrays.asList("uploadId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPortfolioMf = new HashSet<TableInfo.Index>(1);
        _indicesPortfolioMf.add(new TableInfo.Index("index_portfolio_mf_uploadId", false, Arrays.asList("uploadId"), Arrays.asList("ASC")));
        final TableInfo _infoPortfolioMf = new TableInfo("portfolio_mf", _columnsPortfolioMf, _foreignKeysPortfolioMf, _indicesPortfolioMf);
        final TableInfo _existingPortfolioMf = TableInfo.read(db, "portfolio_mf");
        if (!_infoPortfolioMf.equals(_existingPortfolioMf)) {
          return new RoomOpenHelper.ValidationResult(false, "portfolio_mf(com.portfoliocompass.database.entity.MutualFundEntity).\n"
                  + " Expected:\n" + _infoPortfolioMf + "\n"
                  + " Found:\n" + _existingPortfolioMf);
        }
        final HashMap<String, TableInfo.Column> _columnsPriceCache = new HashMap<String, TableInfo.Column>(6);
        _columnsPriceCache.put("symbol", new TableInfo.Column("symbol", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceCache.put("price", new TableInfo.Column("price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceCache.put("previousClose", new TableInfo.Column("previousClose", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceCache.put("changePct", new TableInfo.Column("changePct", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceCache.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceCache.put("source", new TableInfo.Column("source", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPriceCache = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPriceCache = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPriceCache = new TableInfo("price_cache", _columnsPriceCache, _foreignKeysPriceCache, _indicesPriceCache);
        final TableInfo _existingPriceCache = TableInfo.read(db, "price_cache");
        if (!_infoPriceCache.equals(_existingPriceCache)) {
          return new RoomOpenHelper.ValidationResult(false, "price_cache(com.portfoliocompass.database.entity.PriceCacheEntity).\n"
                  + " Expected:\n" + _infoPriceCache + "\n"
                  + " Found:\n" + _existingPriceCache);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "5a6d0250441b87cfc8c4754d94866e4a", "a388f3d07f46520a83e74db8f83d4e8e");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "portfolio_uploads","portfolio_stocks","portfolio_mf","price_cache");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `portfolio_uploads`");
      _db.execSQL("DELETE FROM `portfolio_stocks`");
      _db.execSQL("DELETE FROM `portfolio_mf`");
      _db.execSQL("DELETE FROM `price_cache`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(PortfolioUploadDao.class, PortfolioUploadDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(StockDao.class, StockDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MutualFundDao.class, MutualFundDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PriceCacheDao.class, PriceCacheDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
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
  public PortfolioUploadDao portfolioUploadDao() {
    if (_portfolioUploadDao != null) {
      return _portfolioUploadDao;
    } else {
      synchronized(this) {
        if(_portfolioUploadDao == null) {
          _portfolioUploadDao = new PortfolioUploadDao_Impl(this);
        }
        return _portfolioUploadDao;
      }
    }
  }

  @Override
  public StockDao stockDao() {
    if (_stockDao != null) {
      return _stockDao;
    } else {
      synchronized(this) {
        if(_stockDao == null) {
          _stockDao = new StockDao_Impl(this);
        }
        return _stockDao;
      }
    }
  }

  @Override
  public MutualFundDao mutualFundDao() {
    if (_mutualFundDao != null) {
      return _mutualFundDao;
    } else {
      synchronized(this) {
        if(_mutualFundDao == null) {
          _mutualFundDao = new MutualFundDao_Impl(this);
        }
        return _mutualFundDao;
      }
    }
  }

  @Override
  public PriceCacheDao priceCacheDao() {
    if (_priceCacheDao != null) {
      return _priceCacheDao;
    } else {
      synchronized(this) {
        if(_priceCacheDao == null) {
          _priceCacheDao = new PriceCacheDao_Impl(this);
        }
        return _priceCacheDao;
      }
    }
  }
}
