package com.example.myapplication.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.myapplication.data.dao.CartDao
import com.example.myapplication.data.dao.OrderDao
import com.example.myapplication.data.dao.ProductDao
import com.example.myapplication.data.entity.CartItem
import com.example.myapplication.data.entity.Order
import com.example.myapplication.data.entity.Product
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Product::class, CartItem::class, Order::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun cartDao(): CartDao
    abstract fun orderDao(): OrderDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
            }
        }

        private fun buildDatabase(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "taobao_db"
            )
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        CoroutineScope(Dispatchers.IO).launch {
                            getInstance(context).productDao().insertAll(getSampleProducts())
                        }
                    }
                })
                .build()
        }

        private fun getSampleProducts(): List<Product> = listOf(
            Product(name = "苹果 iPhone 16 Pro Max", price = 9999.00, originalPrice = 10999.00,
                imageUrl = "https://picsum.photos/400/400?random=1",
                description = "全新A18 Pro芯片，钛金属设计，4800万像素主摄，支持USB-C接口，续航大幅提升",
                category = "手机数码", sales = 12580, rating = 4.9f),
            Product(name = "华为 Mate 70 Pro", price = 6999.00, originalPrice = 7999.00,
                imageUrl = "https://picsum.photos/400/400?random=2",
                description = "麒麟9100芯片，卫星通信，XMAGE影像系统，昆仑玻璃，鸿蒙OS",
                category = "手机数码", sales = 9870, rating = 4.8f),
            Product(name = "小米 15 Ultra", price = 5999.00, originalPrice = 6499.00,
                imageUrl = "https://picsum.photos/400/400?random=3",
                description = "骁龙8 Gen4处理器，徕卡光学镜头，120W快充，2K超感屏",
                category = "手机数码", sales = 7650, rating = 4.7f),
            Product(name = "Nike Air Jordan 1 经典复刻", price = 1299.00, originalPrice = 1699.00,
                imageUrl = "https://picsum.photos/400/400?random=4",
                description = "经典复刻版，优质皮革鞋面，Air-Sole缓震技术，百搭配色",
                category = "服饰鞋包", sales = 5430, rating = 4.8f),
            Product(name = "Adidas Ultraboost 跑鞋", price = 899.00, originalPrice = 1199.00,
                imageUrl = "https://picsum.photos/400/400?random=5",
                description = "Boost中底科技，Primeknit编织鞋面，Continental橡胶外底",
                category = "服饰鞋包", sales = 4210, rating = 4.6f),
            Product(name = "优衣库轻薄羽绒服", price = 499.00, originalPrice = 699.00,
                imageUrl = "https://picsum.photos/400/400?random=6",
                description = "90%白鹅绒填充，轻薄保暖，可收纳设计，防水面料",
                category = "服饰鞋包", sales = 8900, rating = 4.7f),
            Product(name = "三只松鼠坚果大礼包", price = 99.00, originalPrice = 149.00,
                imageUrl = "https://picsum.photos/400/400?random=7",
                description = "每日坚果混合装，包含夏威夷果、腰果、巴旦木等7种坚果，新鲜直达",
                category = "食品生鲜", sales = 25600, rating = 4.8f),
            Product(name = "良品铺子零食礼盒", price = 79.00, originalPrice = 128.00,
                imageUrl = "https://picsum.photos/400/400?random=8",
                description = "精选12款人气零食，独立小包装，办公休闲必备",
                category = "食品生鲜", sales = 18900, rating = 4.6f),
            Product(name = "阳澄湖大闸蟹礼券", price = 399.00, originalPrice = 599.00,
                imageUrl = "https://picsum.photos/400/400?random=9",
                description = "正宗阳澄湖大闸蟹，4对装，公蟹4两母蟹3两，顺丰冷链直达",
                category = "食品生鲜", sales = 3200, rating = 4.9f),
            Product(name = "雅诗兰黛小棕瓶精华", price = 690.00, originalPrice = 890.00,
                imageUrl = "https://picsum.photos/400/400?random=10",
                description = "第七代小棕瓶，夜间修护精华，改善细纹，提亮肤色",
                category = "美妆护肤", sales = 15600, rating = 4.8f),
            Product(name = "兰蔻持妆粉底液", price = 450.00, originalPrice = 580.00,
                imageUrl = "https://picsum.photos/400/400?random=11",
                description = "SPF38防晒，24小时持妆，轻薄透气不卡粉",
                category = "美妆护肤", sales = 12300, rating = 4.7f),
            Product(name = "SK-II 护肤精华露", price = 1370.00, originalPrice = 1590.00,
                imageUrl = "https://picsum.photos/400/400?random=12",
                description = "神仙水230ml，含有超过90%天然活酵母精萃PITERA",
                category = "美妆护肤", sales = 8900, rating = 4.9f),
            Product(name = "小米智能扫地机器人", price = 1999.00, originalPrice = 2499.00,
                imageUrl = "https://picsum.photos/400/400?random=13",
                description = "LDS激光导航，5000Pa大吸力，自动集尘，支持米家APP控制",
                category = "家居家装", sales = 6700, rating = 4.7f),
            Product(name = "网易严选乳胶枕", price = 199.00, originalPrice = 299.00,
                imageUrl = "https://picsum.photos/400/400?random=14",
                description = "泰国进口天然乳胶，人体工学曲线设计，透气防螨",
                category = "家居家装", sales = 23400, rating = 4.6f),
            Product(name = "乐高机械组兰博基尼", price = 2999.00, originalPrice = 3499.00,
                imageUrl = "https://picsum.photos/400/400?random=15",
                description = "1:8比例还原，3696颗粒，可动V12引擎，适合18岁以上",
                category = "母婴玩具", sales = 4500, rating = 4.9f),
            Product(name = "戴森V15无线吸尘器", price = 4990.00, originalPrice = 5490.00,
                imageUrl = "https://picsum.photos/400/400?random=16",
                description = "激光探测微尘，LCD屏实时显示，整机HEPA过滤，续航60分钟",
                category = "家居家装", sales = 5600, rating = 4.8f),
            Product(name = "Sony WH-1000XM5降噪耳机", price = 2499.00, originalPrice = 2999.00,
                imageUrl = "https://picsum.photos/400/400?random=17",
                description = "行业领先降噪，30小时续航，快充3分钟播放3小时",
                category = "手机数码", sales = 7800, rating = 4.8f),
            Product(name = "Apple Watch Ultra 2", price = 6499.00, originalPrice = 6999.00,
                imageUrl = "https://picsum.photos/400/400?random=18",
                description = "49毫米钛金属表壳，精准双频GPS，2000尼特亮度，深度计",
                category = "手机数码", sales = 3400, rating = 4.7f),
        )
    }
}
