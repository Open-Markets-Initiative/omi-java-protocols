package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.TextView;

/**
 * Represents the RepoQuoteMessage message from the BondA protocol.
 *
 * <p>
 * REPO Quote (IFMSRPD0025) — Bonds A RPO. 5-level depth + designated bid levels 1-10 with REPO amounts.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RepoQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Repo Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1382;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 8;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 10;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 12;

    /**
     * Where {@link #processingTimeOfTradingSystem()} starts, from the message's start.
     */
    public static final int PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET = 24;

    /**
     * Where {@link #durationOfTermRepo()} starts, from the message's start.
     */
    public static final int DURATION_OF_TERM_REPO_OFFSET = 36;

    /**
     * Where {@link #askLevel1Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_PRICE_OFFSET = 40;

    /**
     * Where {@link #bidLevel1Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_PRICE_OFFSET = 51;

    /**
     * Where {@link #askLevel1RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_REMAINING_QUANTITY_OFFSET = 62;

    /**
     * Where {@link #bidLevel1RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_REMAINING_QUANTITY_OFFSET = 77;

    /**
     * Where {@link #askLevel1TradingAmount()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_TRADING_AMOUNT_OFFSET = 92;

    /**
     * The decimal places of {@link #askLevel1TradingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_LEVEL_1_TRADING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #totalBidLevel1Price()} starts, from the message's start.
     */
    public static final int TOTAL_BID_LEVEL_1_PRICE_OFFSET = 114;

    /**
     * Where {@link #totalBidLevel1RemainingQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_BID_LEVEL_1_REMAINING_QUANTITY_OFFSET = 125;

    /**
     * Where {@link #bidLevel1IncludingGc()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_INCLUDING_GC_OFFSET = 140;

    /**
     * Where {@link #askPerTypeLevel1Price()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_1_PRICE_OFFSET = 141;

    /**
     * Where {@link #bidPerTypeLevel1Price()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_LEVEL_1_PRICE_OFFSET = 152;

    /**
     * Where {@link #askPerTypeLevel1RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_1_REMAINING_QUANTITY_OFFSET = 163;

    /**
     * Where {@link #bidPerTypeLevel1RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_LEVEL_1_REMAINING_QUANTITY_OFFSET = 178;

    /**
     * Where {@link #askPerTypeLevel1TradingAmount()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_1_TRADING_AMOUNT_OFFSET = 193;

    /**
     * The decimal places of {@link #askPerTypeLevel1TradingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_PER_TYPE_LEVEL_1_TRADING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #askLevel2Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_PRICE_OFFSET = 215;

    /**
     * Where {@link #bidLevel2Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_PRICE_OFFSET = 226;

    /**
     * Where {@link #askLevel2RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_REMAINING_QUANTITY_OFFSET = 237;

    /**
     * Where {@link #bidLevel2RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_REMAINING_QUANTITY_OFFSET = 252;

    /**
     * Where {@link #askLevel2TradingAmount()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_TRADING_AMOUNT_OFFSET = 267;

    /**
     * The decimal places of {@link #askLevel2TradingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_LEVEL_2_TRADING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #totalBidLevel2Price()} starts, from the message's start.
     */
    public static final int TOTAL_BID_LEVEL_2_PRICE_OFFSET = 289;

    /**
     * Where {@link #totalBidLevel2RemainingQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_BID_LEVEL_2_REMAINING_QUANTITY_OFFSET = 300;

    /**
     * Where {@link #bidLevel2IncludingGc()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_INCLUDING_GC_OFFSET = 315;

    /**
     * Where {@link #askPerTypeLevel2Price()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_2_PRICE_OFFSET = 316;

    /**
     * Where {@link #bidPerTypeLevel2Price()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_LEVEL_2_PRICE_OFFSET = 327;

    /**
     * Where {@link #askPerTypeLevel2RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_2_REMAINING_QUANTITY_OFFSET = 338;

    /**
     * Where {@link #bidPerTypeLevel2RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_LEVEL_2_REMAINING_QUANTITY_OFFSET = 353;

    /**
     * Where {@link #askPerTypeLevel2TradingAmount()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_2_TRADING_AMOUNT_OFFSET = 368;

    /**
     * The decimal places of {@link #askPerTypeLevel2TradingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_PER_TYPE_LEVEL_2_TRADING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #askLevel3Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_PRICE_OFFSET = 390;

    /**
     * Where {@link #bidLevel3Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_PRICE_OFFSET = 401;

    /**
     * Where {@link #askLevel3RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_REMAINING_QUANTITY_OFFSET = 412;

    /**
     * Where {@link #bidLevel3RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_REMAINING_QUANTITY_OFFSET = 427;

    /**
     * Where {@link #askLevel3TradingAmount()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_TRADING_AMOUNT_OFFSET = 442;

    /**
     * The decimal places of {@link #askLevel3TradingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_LEVEL_3_TRADING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #totalBidLevel3Price()} starts, from the message's start.
     */
    public static final int TOTAL_BID_LEVEL_3_PRICE_OFFSET = 464;

    /**
     * Where {@link #totalBidLevel3RemainingQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_BID_LEVEL_3_REMAINING_QUANTITY_OFFSET = 475;

    /**
     * Where {@link #bidLevel3IncludingGc()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_INCLUDING_GC_OFFSET = 490;

    /**
     * Where {@link #askPerTypeLevel3Price()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_3_PRICE_OFFSET = 491;

    /**
     * Where {@link #bidPerTypeLevel3Price()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_LEVEL_3_PRICE_OFFSET = 502;

    /**
     * Where {@link #askPerTypeLevel3RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_3_REMAINING_QUANTITY_OFFSET = 513;

    /**
     * Where {@link #bidPerTypeLevel3RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_LEVEL_3_REMAINING_QUANTITY_OFFSET = 528;

    /**
     * Where {@link #askPerTypeLevel3TradingAmount()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_3_TRADING_AMOUNT_OFFSET = 543;

    /**
     * The decimal places of {@link #askPerTypeLevel3TradingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_PER_TYPE_LEVEL_3_TRADING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #askLevel4Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_PRICE_OFFSET = 565;

    /**
     * Where {@link #bidLevel4Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_PRICE_OFFSET = 576;

    /**
     * Where {@link #askLevel4RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_REMAINING_QUANTITY_OFFSET = 587;

    /**
     * Where {@link #bidLevel4RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_REMAINING_QUANTITY_OFFSET = 602;

    /**
     * Where {@link #askLevel4TradingAmount()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_TRADING_AMOUNT_OFFSET = 617;

    /**
     * The decimal places of {@link #askLevel4TradingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_LEVEL_4_TRADING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #totalBidLevel4Price()} starts, from the message's start.
     */
    public static final int TOTAL_BID_LEVEL_4_PRICE_OFFSET = 639;

    /**
     * Where {@link #totalBidLevel4RemainingQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_BID_LEVEL_4_REMAINING_QUANTITY_OFFSET = 650;

    /**
     * Where {@link #bidLevel4IncludingGc()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_INCLUDING_GC_OFFSET = 665;

    /**
     * Where {@link #askPerTypeLevel4Price()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_4_PRICE_OFFSET = 666;

    /**
     * Where {@link #bidPerTypeLevel4Price()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_LEVEL_4_PRICE_OFFSET = 677;

    /**
     * Where {@link #askPerTypeLevel4RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_4_REMAINING_QUANTITY_OFFSET = 688;

    /**
     * Where {@link #bidPerTypeLevel4RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_LEVEL_4_REMAINING_QUANTITY_OFFSET = 703;

    /**
     * Where {@link #askPerTypeLevel4TradingAmount()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_4_TRADING_AMOUNT_OFFSET = 718;

    /**
     * The decimal places of {@link #askPerTypeLevel4TradingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_PER_TYPE_LEVEL_4_TRADING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #askLevel5Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_PRICE_OFFSET = 740;

    /**
     * Where {@link #bidLevel5Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_PRICE_OFFSET = 751;

    /**
     * Where {@link #askLevel5RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_REMAINING_QUANTITY_OFFSET = 762;

    /**
     * Where {@link #bidLevel5RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_REMAINING_QUANTITY_OFFSET = 777;

    /**
     * Where {@link #askLevel5TradingAmount()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_TRADING_AMOUNT_OFFSET = 792;

    /**
     * The decimal places of {@link #askLevel5TradingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_LEVEL_5_TRADING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #totalBidLevel5Price()} starts, from the message's start.
     */
    public static final int TOTAL_BID_LEVEL_5_PRICE_OFFSET = 814;

    /**
     * Where {@link #totalBidLevel5RemainingQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_BID_LEVEL_5_REMAINING_QUANTITY_OFFSET = 825;

    /**
     * Where {@link #bidLevel5IncludingGc()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_INCLUDING_GC_OFFSET = 840;

    /**
     * Where {@link #askPerTypeLevel5Price()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_5_PRICE_OFFSET = 841;

    /**
     * Where {@link #bidPerTypeLevel5Price()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_LEVEL_5_PRICE_OFFSET = 852;

    /**
     * Where {@link #askPerTypeLevel5RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_5_REMAINING_QUANTITY_OFFSET = 863;

    /**
     * Where {@link #bidPerTypeLevel5RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_LEVEL_5_REMAINING_QUANTITY_OFFSET = 878;

    /**
     * Where {@link #askPerTypeLevel5TradingAmount()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_LEVEL_5_TRADING_AMOUNT_OFFSET = 893;

    /**
     * The decimal places of {@link #askPerTypeLevel5TradingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_PER_TYPE_LEVEL_5_TRADING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #askTotalRemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_TOTAL_REMAINING_QUANTITY_OFFSET = 915;

    /**
     * Where {@link #bidTotalRemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_TOTAL_REMAINING_QUANTITY_OFFSET = 930;

    /**
     * Where {@link #askPerTypeTotalRemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET = 945;

    /**
     * Where {@link #bidPerTypeTotalRemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET = 960;

    /**
     * Where {@link #designatedBidLevel1Price()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_1_PRICE_OFFSET = 975;

    /**
     * Where {@link #designatedBidLevel1RepoRemainingQuantity()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_1_REPO_REMAINING_QUANTITY_OFFSET = 986;

    /**
     * Where {@link #designatedBidLevel1Isin()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_1_ISIN_OFFSET = 1001;

    /**
     * Where {@link #designatedBidLevel2Price()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_2_PRICE_OFFSET = 1013;

    /**
     * Where {@link #designatedBidLevel2RepoRemainingQuantity()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_2_REPO_REMAINING_QUANTITY_OFFSET = 1024;

    /**
     * Where {@link #designatedBidLevel2Isin()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_2_ISIN_OFFSET = 1039;

    /**
     * Where {@link #designatedBidLevel3Price()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_3_PRICE_OFFSET = 1051;

    /**
     * Where {@link #designatedBidLevel3RepoRemainingQuantity()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_3_REPO_REMAINING_QUANTITY_OFFSET = 1062;

    /**
     * Where {@link #designatedBidLevel3Isin()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_3_ISIN_OFFSET = 1077;

    /**
     * Where {@link #designatedBidLevel4Price()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_4_PRICE_OFFSET = 1089;

    /**
     * Where {@link #designatedBidLevel4RepoRemainingQuantity()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_4_REPO_REMAINING_QUANTITY_OFFSET = 1100;

    /**
     * Where {@link #designatedBidLevel4Isin()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_4_ISIN_OFFSET = 1115;

    /**
     * Where {@link #designatedBidLevel5Price()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_5_PRICE_OFFSET = 1127;

    /**
     * Where {@link #designatedBidLevel5RepoRemainingQuantity()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_5_REPO_REMAINING_QUANTITY_OFFSET = 1138;

    /**
     * Where {@link #designatedBidLevel5Isin()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_5_ISIN_OFFSET = 1153;

    /**
     * Where {@link #designatedBidLevel6Price()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_6_PRICE_OFFSET = 1165;

    /**
     * Where {@link #designatedBidLevel6RepoRemainingQuantity()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_6_REPO_REMAINING_QUANTITY_OFFSET = 1176;

    /**
     * Where {@link #designatedBidLevel6Isin()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_6_ISIN_OFFSET = 1191;

    /**
     * Where {@link #designatedBidLevel7Price()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_7_PRICE_OFFSET = 1203;

    /**
     * Where {@link #designatedBidLevel7RepoRemainingQuantity()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_7_REPO_REMAINING_QUANTITY_OFFSET = 1214;

    /**
     * Where {@link #designatedBidLevel7Isin()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_7_ISIN_OFFSET = 1229;

    /**
     * Where {@link #designatedBidLevel8Price()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_8_PRICE_OFFSET = 1241;

    /**
     * Where {@link #designatedBidLevel8RepoRemainingQuantity()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_8_REPO_REMAINING_QUANTITY_OFFSET = 1252;

    /**
     * Where {@link #designatedBidLevel8Isin()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_8_ISIN_OFFSET = 1267;

    /**
     * Where {@link #designatedBidLevel9Price()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_9_PRICE_OFFSET = 1279;

    /**
     * Where {@link #designatedBidLevel9RepoRemainingQuantity()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_9_REPO_REMAINING_QUANTITY_OFFSET = 1290;

    /**
     * Where {@link #designatedBidLevel9Isin()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_9_ISIN_OFFSET = 1305;

    /**
     * Where {@link #designatedBidLevel10Price()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_10_PRICE_OFFSET = 1317;

    /**
     * Where {@link #designatedBidLevel10RepoRemainingQuantity()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_10_REPO_REMAINING_QUANTITY_OFFSET = 1328;

    /**
     * Where {@link #designatedBidLevel10Isin()} starts, from the message's start.
     */
    public static final int DESIGNATED_BID_LEVEL_10_ISIN_OFFSET = 1343;

    /**
     * Where {@link #designatedBestBidPrice()} starts, from the message's start.
     */
    public static final int DESIGNATED_BEST_BID_PRICE_OFFSET = 1355;

    /**
     * Where {@link #netBidPerTypeTotalRemainingQuantity()} starts, from the message's start.
     */
    public static final int NET_BID_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET = 1366;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 1381;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView askLevel1PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel1PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView totalBidLevel1PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askPerTypeLevel1PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidPerTypeLevel1PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel2PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel2PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView totalBidLevel2PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askPerTypeLevel2PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidPerTypeLevel2PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel3PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel3PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView totalBidLevel3PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askPerTypeLevel3PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidPerTypeLevel3PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel4PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel4PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView totalBidLevel4PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askPerTypeLevel4PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidPerTypeLevel4PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel5PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel5PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView totalBidLevel5PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askPerTypeLevel5PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidPerTypeLevel5PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView designatedBidLevel1PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView designatedBidLevel1IsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView designatedBidLevel2PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView designatedBidLevel2IsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView designatedBidLevel3PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView designatedBidLevel3IsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView designatedBidLevel4PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView designatedBidLevel4IsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView designatedBidLevel5PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView designatedBidLevel5IsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView designatedBidLevel6PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView designatedBidLevel6IsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView designatedBidLevel7PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView designatedBidLevel7IsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView designatedBidLevel8PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView designatedBidLevel8IsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView designatedBidLevel9PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView designatedBidLevel9IsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView designatedBidLevel10PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView designatedBidLevel10IsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView designatedBestBidPriceView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RepoQuoteMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardId() {
        return boardIdView.wrap(buffer, offset + BOARD_ID_OFFSET);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardIdRaw() {
        return (Codec.getShortBE(buffer, offset + BOARD_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionId() {
        return sessionIdView.wrap(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionIdRaw() {
        return (Codec.getShortBE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * ISIN Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * HHMMSSuuuuuu
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long processingTimeOfTradingSystem() {
        return Codec.getClock(buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12, "hhiissffffff");
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long durationOfTermRepo() {
        return Codec.getDigits(buffer, offset + DURATION_OF_TERM_REPO_OFFSET, 4);
    }

    /**
     * The best ask
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel1Price() {
        return askLevel1PriceView.wrap(buffer, offset + ASK_LEVEL_1_PRICE_OFFSET);
    }

    /**
     * The best bid
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel1Price() {
        return bidLevel1PriceView.wrap(buffer, offset + BID_LEVEL_1_PRICE_OFFSET);
    }

    /**
     * The lowest ask remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel1RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * The highest bid remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel1RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask Level 1_Trading Amount
     *
     * @return the raw integer, the value times ten to the power of ASK_LEVEL_1_TRADING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askLevel1TradingAmount() {
        return Codec.getTextDecimal(buffer, offset + ASK_LEVEL_1_TRADING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * Total Bid Level 1_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView totalBidLevel1Price() {
        return totalBidLevel1PriceView.wrap(buffer, offset + TOTAL_BID_LEVEL_1_PRICE_OFFSET);
    }

    /**
     * Total Bid Level 1_volume
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalBidLevel1RemainingQuantity() {
        return Codec.getDigits(buffer, offset + TOTAL_BID_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid Level1 including GC
     *
     * @return the character
     */
    public char bidLevel1IncludingGc() {
        return (char) (buffer.getByte(offset + BID_LEVEL_1_INCLUDING_GC_OFFSET) & 0xFF);
    }

    /**
     * Ask per Type Level 1_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askPerTypeLevel1Price() {
        return askPerTypeLevel1PriceView.wrap(buffer, offset + ASK_PER_TYPE_LEVEL_1_PRICE_OFFSET);
    }

    /**
     * Bid per Type Level 1_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidPerTypeLevel1Price() {
        return bidPerTypeLevel1PriceView.wrap(buffer, offset + BID_PER_TYPE_LEVEL_1_PRICE_OFFSET);
    }

    /**
     * Ask per Type Level 1_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askPerTypeLevel1RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_PER_TYPE_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid per Type Level1_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidPerTypeLevel1RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_PER_TYPE_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask per Type Level 1_Trading Amount
     *
     * @return the raw integer, the value times ten to the power of ASK_PER_TYPE_LEVEL_1_TRADING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askPerTypeLevel1TradingAmount() {
        return Codec.getTextDecimal(buffer, offset + ASK_PER_TYPE_LEVEL_1_TRADING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * The second highest ask price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel2Price() {
        return askLevel2PriceView.wrap(buffer, offset + ASK_LEVEL_2_PRICE_OFFSET);
    }

    /**
     * The second lowest bid price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel2Price() {
        return bidLevel2PriceView.wrap(buffer, offset + BID_LEVEL_2_PRICE_OFFSET);
    }

    /**
     * The second highest ask remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel2RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * The second lowest bid remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel2RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask Level 2_Trading Amount
     *
     * @return the raw integer, the value times ten to the power of ASK_LEVEL_2_TRADING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askLevel2TradingAmount() {
        return Codec.getTextDecimal(buffer, offset + ASK_LEVEL_2_TRADING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * Total Bid Level 2_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView totalBidLevel2Price() {
        return totalBidLevel2PriceView.wrap(buffer, offset + TOTAL_BID_LEVEL_2_PRICE_OFFSET);
    }

    /**
     * Total Bid Level 2_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalBidLevel2RemainingQuantity() {
        return Codec.getDigits(buffer, offset + TOTAL_BID_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid Level 2 including GC
     *
     * @return the character
     */
    public char bidLevel2IncludingGc() {
        return (char) (buffer.getByte(offset + BID_LEVEL_2_INCLUDING_GC_OFFSET) & 0xFF);
    }

    /**
     * Ask per Type Level 2_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askPerTypeLevel2Price() {
        return askPerTypeLevel2PriceView.wrap(buffer, offset + ASK_PER_TYPE_LEVEL_2_PRICE_OFFSET);
    }

    /**
     * Bid per Type Level 2_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidPerTypeLevel2Price() {
        return bidPerTypeLevel2PriceView.wrap(buffer, offset + BID_PER_TYPE_LEVEL_2_PRICE_OFFSET);
    }

    /**
     * Ask per Type Level 2_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askPerTypeLevel2RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_PER_TYPE_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid per Type Level 2_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidPerTypeLevel2RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_PER_TYPE_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask per Type Level 2_Trading Amount
     *
     * @return the raw integer, the value times ten to the power of ASK_PER_TYPE_LEVEL_2_TRADING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askPerTypeLevel2TradingAmount() {
        return Codec.getTextDecimal(buffer, offset + ASK_PER_TYPE_LEVEL_2_TRADING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * The third highest ask price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel3Price() {
        return askLevel3PriceView.wrap(buffer, offset + ASK_LEVEL_3_PRICE_OFFSET);
    }

    /**
     * The third lowest bid price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel3Price() {
        return bidLevel3PriceView.wrap(buffer, offset + BID_LEVEL_3_PRICE_OFFSET);
    }

    /**
     * The third highest ask remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel3RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * The third lowest bid remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel3RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask Level 3_Trading Amount
     *
     * @return the raw integer, the value times ten to the power of ASK_LEVEL_3_TRADING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askLevel3TradingAmount() {
        return Codec.getTextDecimal(buffer, offset + ASK_LEVEL_3_TRADING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * Total Bid Level 3_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView totalBidLevel3Price() {
        return totalBidLevel3PriceView.wrap(buffer, offset + TOTAL_BID_LEVEL_3_PRICE_OFFSET);
    }

    /**
     * Total Bid Level 3_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalBidLevel3RemainingQuantity() {
        return Codec.getDigits(buffer, offset + TOTAL_BID_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid Level 3 including GC
     *
     * @return the character
     */
    public char bidLevel3IncludingGc() {
        return (char) (buffer.getByte(offset + BID_LEVEL_3_INCLUDING_GC_OFFSET) & 0xFF);
    }

    /**
     * Ask per Type Level 3_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askPerTypeLevel3Price() {
        return askPerTypeLevel3PriceView.wrap(buffer, offset + ASK_PER_TYPE_LEVEL_3_PRICE_OFFSET);
    }

    /**
     * Bid per Type Level 3_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidPerTypeLevel3Price() {
        return bidPerTypeLevel3PriceView.wrap(buffer, offset + BID_PER_TYPE_LEVEL_3_PRICE_OFFSET);
    }

    /**
     * Ask per Type Level 3_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askPerTypeLevel3RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_PER_TYPE_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid per Type Level 3_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidPerTypeLevel3RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_PER_TYPE_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask per Type Level 3_Trading Amount
     *
     * @return the raw integer, the value times ten to the power of ASK_PER_TYPE_LEVEL_3_TRADING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askPerTypeLevel3TradingAmount() {
        return Codec.getTextDecimal(buffer, offset + ASK_PER_TYPE_LEVEL_3_TRADING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * The fourth highest ask price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel4Price() {
        return askLevel4PriceView.wrap(buffer, offset + ASK_LEVEL_4_PRICE_OFFSET);
    }

    /**
     * The fourth lowest bid price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel4Price() {
        return bidLevel4PriceView.wrap(buffer, offset + BID_LEVEL_4_PRICE_OFFSET);
    }

    /**
     * The fourth highest ask remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel4RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * The fourth lowest bid remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel4RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask Level 4_Trading Amount
     *
     * @return the raw integer, the value times ten to the power of ASK_LEVEL_4_TRADING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askLevel4TradingAmount() {
        return Codec.getTextDecimal(buffer, offset + ASK_LEVEL_4_TRADING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * Total Bid Level 4_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView totalBidLevel4Price() {
        return totalBidLevel4PriceView.wrap(buffer, offset + TOTAL_BID_LEVEL_4_PRICE_OFFSET);
    }

    /**
     * Total Bid Level 4_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalBidLevel4RemainingQuantity() {
        return Codec.getDigits(buffer, offset + TOTAL_BID_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid Level 4 including GC
     *
     * @return the character
     */
    public char bidLevel4IncludingGc() {
        return (char) (buffer.getByte(offset + BID_LEVEL_4_INCLUDING_GC_OFFSET) & 0xFF);
    }

    /**
     * Ask per Type Level 4_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askPerTypeLevel4Price() {
        return askPerTypeLevel4PriceView.wrap(buffer, offset + ASK_PER_TYPE_LEVEL_4_PRICE_OFFSET);
    }

    /**
     * Bid per Type Level 4_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidPerTypeLevel4Price() {
        return bidPerTypeLevel4PriceView.wrap(buffer, offset + BID_PER_TYPE_LEVEL_4_PRICE_OFFSET);
    }

    /**
     * Ask per Type Level 4_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askPerTypeLevel4RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_PER_TYPE_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid per Type Level 4_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidPerTypeLevel4RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_PER_TYPE_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask per Type Level 4_Trading Amount
     *
     * @return the raw integer, the value times ten to the power of ASK_PER_TYPE_LEVEL_4_TRADING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askPerTypeLevel4TradingAmount() {
        return Codec.getTextDecimal(buffer, offset + ASK_PER_TYPE_LEVEL_4_TRADING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * The fifth highest ask price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel5Price() {
        return askLevel5PriceView.wrap(buffer, offset + ASK_LEVEL_5_PRICE_OFFSET);
    }

    /**
     * The fifth lowest bid price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel5Price() {
        return bidLevel5PriceView.wrap(buffer, offset + BID_LEVEL_5_PRICE_OFFSET);
    }

    /**
     * The fifth highest ask remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel5RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * The fifth lowest bid remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel5RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask Level 5_Trading Amount
     *
     * @return the raw integer, the value times ten to the power of ASK_LEVEL_5_TRADING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askLevel5TradingAmount() {
        return Codec.getTextDecimal(buffer, offset + ASK_LEVEL_5_TRADING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * Total Bid Level 5_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView totalBidLevel5Price() {
        return totalBidLevel5PriceView.wrap(buffer, offset + TOTAL_BID_LEVEL_5_PRICE_OFFSET);
    }

    /**
     * Total Bid Level 5_Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalBidLevel5RemainingQuantity() {
        return Codec.getDigits(buffer, offset + TOTAL_BID_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid Level 5 including GC
     *
     * @return the character
     */
    public char bidLevel5IncludingGc() {
        return (char) (buffer.getByte(offset + BID_LEVEL_5_INCLUDING_GC_OFFSET) & 0xFF);
    }

    /**
     * Ask per Type Level 5_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askPerTypeLevel5Price() {
        return askPerTypeLevel5PriceView.wrap(buffer, offset + ASK_PER_TYPE_LEVEL_5_PRICE_OFFSET);
    }

    /**
     * Bid per Type Level 5_price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidPerTypeLevel5Price() {
        return bidPerTypeLevel5PriceView.wrap(buffer, offset + BID_PER_TYPE_LEVEL_5_PRICE_OFFSET);
    }

    /**
     * Ask per Type Level 5_Volume
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askPerTypeLevel5RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_PER_TYPE_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid per Type Level 5_Volume
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidPerTypeLevel5RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_PER_TYPE_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask per Type Level 5_Trading Amount
     *
     * @return the raw integer, the value times ten to the power of ASK_PER_TYPE_LEVEL_5_TRADING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askPerTypeLevel5TradingAmount() {
        return Codec.getTextDecimal(buffer, offset + ASK_PER_TYPE_LEVEL_5_TRADING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * Ask total remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askTotalRemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid total remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidTotalRemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask per Type_Total Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askPerTypeTotalRemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid per Type_Total Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidPerTypeTotalRemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Designated Bid Level 1_Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel1Price() {
        return designatedBidLevel1PriceView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_1_PRICE_OFFSET);
    }

    /**
     * Designated Bid Level 1_REPO Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long designatedBidLevel1RepoRemainingQuantity() {
        return Codec.getDigits(buffer, offset + DESIGNATED_BID_LEVEL_1_REPO_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Designated Bid Level 1_ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel1Isin() {
        return designatedBidLevel1IsinView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_1_ISIN_OFFSET);
    }

    /**
     * Designated Bid Level 2_Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel2Price() {
        return designatedBidLevel2PriceView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_2_PRICE_OFFSET);
    }

    /**
     * Designated Bid Level 2_REPO Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long designatedBidLevel2RepoRemainingQuantity() {
        return Codec.getDigits(buffer, offset + DESIGNATED_BID_LEVEL_2_REPO_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Designated Bid Level 2_ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel2Isin() {
        return designatedBidLevel2IsinView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_2_ISIN_OFFSET);
    }

    /**
     * Designated Bid Level 3_Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel3Price() {
        return designatedBidLevel3PriceView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_3_PRICE_OFFSET);
    }

    /**
     * Designated Bid Level 3_REPO Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long designatedBidLevel3RepoRemainingQuantity() {
        return Codec.getDigits(buffer, offset + DESIGNATED_BID_LEVEL_3_REPO_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Designated Bid Level 3_ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel3Isin() {
        return designatedBidLevel3IsinView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_3_ISIN_OFFSET);
    }

    /**
     * Designated Bid Level 4_Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel4Price() {
        return designatedBidLevel4PriceView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_4_PRICE_OFFSET);
    }

    /**
     * Designated Bid Level 4_REPO Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long designatedBidLevel4RepoRemainingQuantity() {
        return Codec.getDigits(buffer, offset + DESIGNATED_BID_LEVEL_4_REPO_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Designated Bid Level 4_ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel4Isin() {
        return designatedBidLevel4IsinView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_4_ISIN_OFFSET);
    }

    /**
     * Designated Bid Level 5_Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel5Price() {
        return designatedBidLevel5PriceView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_5_PRICE_OFFSET);
    }

    /**
     * Designated Bid Level 5_REPO Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long designatedBidLevel5RepoRemainingQuantity() {
        return Codec.getDigits(buffer, offset + DESIGNATED_BID_LEVEL_5_REPO_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Designated Bid Level 5_ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel5Isin() {
        return designatedBidLevel5IsinView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_5_ISIN_OFFSET);
    }

    /**
     * Designated Bid Level 6_Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel6Price() {
        return designatedBidLevel6PriceView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_6_PRICE_OFFSET);
    }

    /**
     * Designated Bid Level 6_REPO Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long designatedBidLevel6RepoRemainingQuantity() {
        return Codec.getDigits(buffer, offset + DESIGNATED_BID_LEVEL_6_REPO_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Designated Bid Level 6_ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel6Isin() {
        return designatedBidLevel6IsinView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_6_ISIN_OFFSET);
    }

    /**
     * Designated Bid Level 7_Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel7Price() {
        return designatedBidLevel7PriceView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_7_PRICE_OFFSET);
    }

    /**
     * Designated Bid Level 7_REPO Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long designatedBidLevel7RepoRemainingQuantity() {
        return Codec.getDigits(buffer, offset + DESIGNATED_BID_LEVEL_7_REPO_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Designated Bid Level 7_ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel7Isin() {
        return designatedBidLevel7IsinView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_7_ISIN_OFFSET);
    }

    /**
     * Designated Bid Level 8_Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel8Price() {
        return designatedBidLevel8PriceView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_8_PRICE_OFFSET);
    }

    /**
     * Designated Bid Level 8_REPO Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long designatedBidLevel8RepoRemainingQuantity() {
        return Codec.getDigits(buffer, offset + DESIGNATED_BID_LEVEL_8_REPO_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Designated Bid Level 8_ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel8Isin() {
        return designatedBidLevel8IsinView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_8_ISIN_OFFSET);
    }

    /**
     * Designated Bid Level 9_Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel9Price() {
        return designatedBidLevel9PriceView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_9_PRICE_OFFSET);
    }

    /**
     * Designated Bid Level 9_REPO Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long designatedBidLevel9RepoRemainingQuantity() {
        return Codec.getDigits(buffer, offset + DESIGNATED_BID_LEVEL_9_REPO_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Designated Bid Level 9_ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel9Isin() {
        return designatedBidLevel9IsinView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_9_ISIN_OFFSET);
    }

    /**
     * Designated Bid Level 10_Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel10Price() {
        return designatedBidLevel10PriceView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_10_PRICE_OFFSET);
    }

    /**
     * Designated Bid Level 10 REPO Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long designatedBidLevel10RepoRemainingQuantity() {
        return Codec.getDigits(buffer, offset + DESIGNATED_BID_LEVEL_10_REPO_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Designated Bid Level 10_ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBidLevel10Isin() {
        return designatedBidLevel10IsinView.wrap(buffer, offset + DESIGNATED_BID_LEVEL_10_ISIN_OFFSET);
    }

    /**
     * Designated Best Bid_Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView designatedBestBidPrice() {
        return designatedBestBidPriceView.wrap(buffer, offset + DESIGNATED_BEST_BID_PRICE_OFFSET);
    }

    /**
     * Net Bid per Type_Total Remaining Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long netBidPerTypeTotalRemainingQuantity() {
        return Codec.getDigits(buffer, offset + NET_BID_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", boardId=").append(boardId());
        builder.append(", sessionId=").append(sessionId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", processingTimeOfTradingSystem=");
        Codec.appendText(builder, buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12);
        builder.append(", durationOfTermRepo=");
        Codec.appendText(builder, buffer, offset + DURATION_OF_TERM_REPO_OFFSET, 4);
        builder.append(", askLevel1Price=").append(askLevel1Price());
        builder.append(", bidLevel1Price=").append(bidLevel1Price());
        builder.append(", askLevel1RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel1RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askLevel1TradingAmount=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_1_TRADING_AMOUNT_OFFSET, 22);
        builder.append(", totalBidLevel1Price=").append(totalBidLevel1Price());
        builder.append(", totalBidLevel1RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + TOTAL_BID_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel1IncludingGc=").append(bidLevel1IncludingGc());
        builder.append(", askPerTypeLevel1Price=").append(askPerTypeLevel1Price());
        builder.append(", bidPerTypeLevel1Price=").append(bidPerTypeLevel1Price());
        builder.append(", askPerTypeLevel1RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidPerTypeLevel1RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_PER_TYPE_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askPerTypeLevel1TradingAmount=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_LEVEL_1_TRADING_AMOUNT_OFFSET, 22);
        builder.append(", askLevel2Price=").append(askLevel2Price());
        builder.append(", bidLevel2Price=").append(bidLevel2Price());
        builder.append(", askLevel2RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel2RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askLevel2TradingAmount=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_2_TRADING_AMOUNT_OFFSET, 22);
        builder.append(", totalBidLevel2Price=").append(totalBidLevel2Price());
        builder.append(", totalBidLevel2RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + TOTAL_BID_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel2IncludingGc=").append(bidLevel2IncludingGc());
        builder.append(", askPerTypeLevel2Price=").append(askPerTypeLevel2Price());
        builder.append(", bidPerTypeLevel2Price=").append(bidPerTypeLevel2Price());
        builder.append(", askPerTypeLevel2RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidPerTypeLevel2RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_PER_TYPE_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askPerTypeLevel2TradingAmount=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_LEVEL_2_TRADING_AMOUNT_OFFSET, 22);
        builder.append(", askLevel3Price=").append(askLevel3Price());
        builder.append(", bidLevel3Price=").append(bidLevel3Price());
        builder.append(", askLevel3RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel3RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askLevel3TradingAmount=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_3_TRADING_AMOUNT_OFFSET, 22);
        builder.append(", totalBidLevel3Price=").append(totalBidLevel3Price());
        builder.append(", totalBidLevel3RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + TOTAL_BID_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel3IncludingGc=").append(bidLevel3IncludingGc());
        builder.append(", askPerTypeLevel3Price=").append(askPerTypeLevel3Price());
        builder.append(", bidPerTypeLevel3Price=").append(bidPerTypeLevel3Price());
        builder.append(", askPerTypeLevel3RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidPerTypeLevel3RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_PER_TYPE_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askPerTypeLevel3TradingAmount=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_LEVEL_3_TRADING_AMOUNT_OFFSET, 22);
        builder.append(", askLevel4Price=").append(askLevel4Price());
        builder.append(", bidLevel4Price=").append(bidLevel4Price());
        builder.append(", askLevel4RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel4RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askLevel4TradingAmount=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_4_TRADING_AMOUNT_OFFSET, 22);
        builder.append(", totalBidLevel4Price=").append(totalBidLevel4Price());
        builder.append(", totalBidLevel4RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + TOTAL_BID_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel4IncludingGc=").append(bidLevel4IncludingGc());
        builder.append(", askPerTypeLevel4Price=").append(askPerTypeLevel4Price());
        builder.append(", bidPerTypeLevel4Price=").append(bidPerTypeLevel4Price());
        builder.append(", askPerTypeLevel4RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidPerTypeLevel4RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_PER_TYPE_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askPerTypeLevel4TradingAmount=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_LEVEL_4_TRADING_AMOUNT_OFFSET, 22);
        builder.append(", askLevel5Price=").append(askLevel5Price());
        builder.append(", bidLevel5Price=").append(bidLevel5Price());
        builder.append(", askLevel5RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel5RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askLevel5TradingAmount=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_5_TRADING_AMOUNT_OFFSET, 22);
        builder.append(", totalBidLevel5Price=").append(totalBidLevel5Price());
        builder.append(", totalBidLevel5RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + TOTAL_BID_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel5IncludingGc=").append(bidLevel5IncludingGc());
        builder.append(", askPerTypeLevel5Price=").append(askPerTypeLevel5Price());
        builder.append(", bidPerTypeLevel5Price=").append(bidPerTypeLevel5Price());
        builder.append(", askPerTypeLevel5RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidPerTypeLevel5RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_PER_TYPE_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askPerTypeLevel5TradingAmount=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_LEVEL_5_TRADING_AMOUNT_OFFSET, 22);
        builder.append(", askTotalRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidTotalRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askPerTypeTotalRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidPerTypeTotalRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", designatedBidLevel1Price=").append(designatedBidLevel1Price());
        builder.append(", designatedBidLevel1RepoRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + DESIGNATED_BID_LEVEL_1_REPO_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", designatedBidLevel1Isin=").append(designatedBidLevel1Isin());
        builder.append(", designatedBidLevel2Price=").append(designatedBidLevel2Price());
        builder.append(", designatedBidLevel2RepoRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + DESIGNATED_BID_LEVEL_2_REPO_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", designatedBidLevel2Isin=").append(designatedBidLevel2Isin());
        builder.append(", designatedBidLevel3Price=").append(designatedBidLevel3Price());
        builder.append(", designatedBidLevel3RepoRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + DESIGNATED_BID_LEVEL_3_REPO_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", designatedBidLevel3Isin=").append(designatedBidLevel3Isin());
        builder.append(", designatedBidLevel4Price=").append(designatedBidLevel4Price());
        builder.append(", designatedBidLevel4RepoRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + DESIGNATED_BID_LEVEL_4_REPO_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", designatedBidLevel4Isin=").append(designatedBidLevel4Isin());
        builder.append(", designatedBidLevel5Price=").append(designatedBidLevel5Price());
        builder.append(", designatedBidLevel5RepoRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + DESIGNATED_BID_LEVEL_5_REPO_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", designatedBidLevel5Isin=").append(designatedBidLevel5Isin());
        builder.append(", designatedBidLevel6Price=").append(designatedBidLevel6Price());
        builder.append(", designatedBidLevel6RepoRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + DESIGNATED_BID_LEVEL_6_REPO_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", designatedBidLevel6Isin=").append(designatedBidLevel6Isin());
        builder.append(", designatedBidLevel7Price=").append(designatedBidLevel7Price());
        builder.append(", designatedBidLevel7RepoRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + DESIGNATED_BID_LEVEL_7_REPO_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", designatedBidLevel7Isin=").append(designatedBidLevel7Isin());
        builder.append(", designatedBidLevel8Price=").append(designatedBidLevel8Price());
        builder.append(", designatedBidLevel8RepoRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + DESIGNATED_BID_LEVEL_8_REPO_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", designatedBidLevel8Isin=").append(designatedBidLevel8Isin());
        builder.append(", designatedBidLevel9Price=").append(designatedBidLevel9Price());
        builder.append(", designatedBidLevel9RepoRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + DESIGNATED_BID_LEVEL_9_REPO_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", designatedBidLevel9Isin=").append(designatedBidLevel9Isin());
        builder.append(", designatedBidLevel10Price=").append(designatedBidLevel10Price());
        builder.append(", designatedBidLevel10RepoRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + DESIGNATED_BID_LEVEL_10_REPO_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", designatedBidLevel10Isin=").append(designatedBidLevel10Isin());
        builder.append(", designatedBestBidPrice=").append(designatedBestBidPrice());
        builder.append(", netBidPerTypeTotalRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + NET_BID_PER_TYPE_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
