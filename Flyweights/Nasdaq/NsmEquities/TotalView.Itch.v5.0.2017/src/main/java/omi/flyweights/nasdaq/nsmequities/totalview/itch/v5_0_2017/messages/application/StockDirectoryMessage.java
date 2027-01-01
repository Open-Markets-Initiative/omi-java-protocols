package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums.Authenticity;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums.EtpFlag;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums.FinancialStatusIndicator;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums.InverseIndicator;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums.IpoFlag;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums.IssueClassification;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums.LuldReferencePriceTier;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums.MarketCategory;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums.RoundLotsOnly;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums.ShortSaleThresholdIndicator;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.types.TextView;

/**
 * Represents the StockDirectoryMessage message from the TotalView protocol.
 *
 * <p>
 * Market data redistributors should process this message to populate the Financial Status Indicator (required display field) and the Market Category (recommended display field) for NASDAQ-listed issues.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StockDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stock Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #stockLocate()} starts, from the message's start.
     */
    public static final int STOCK_LOCATE_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 10;

    /**
     * Where {@link #marketCategory()} starts, from the message's start.
     */
    public static final int MARKET_CATEGORY_OFFSET = 18;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 19;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 20;

    /**
     * Where {@link #roundLotsOnly()} starts, from the message's start.
     */
    public static final int ROUND_LOTS_ONLY_OFFSET = 24;

    /**
     * Where {@link #issueClassification()} starts, from the message's start.
     */
    public static final int ISSUE_CLASSIFICATION_OFFSET = 25;

    /**
     * Where {@link #issueSubType()} starts, from the message's start.
     */
    public static final int ISSUE_SUB_TYPE_OFFSET = 26;

    /**
     * Where {@link #authenticity()} starts, from the message's start.
     */
    public static final int AUTHENTICITY_OFFSET = 28;

    /**
     * Where {@link #shortSaleThresholdIndicator()} starts, from the message's start.
     */
    public static final int SHORT_SALE_THRESHOLD_INDICATOR_OFFSET = 29;

    /**
     * Where {@link #ipoFlag()} starts, from the message's start.
     */
    public static final int IPO_FLAG_OFFSET = 30;

    /**
     * Where {@link #luldReferencePriceTier()} starts, from the message's start.
     */
    public static final int LULD_REFERENCE_PRICE_TIER_OFFSET = 31;

    /**
     * Where {@link #etpFlag()} starts, from the message's start.
     */
    public static final int ETP_FLAG_OFFSET = 32;

    /**
     * Where {@link #etpLeverageFactor()} starts, from the message's start.
     */
    public static final int ETP_LEVERAGE_FACTOR_OFFSET = 33;

    /**
     * Where {@link #inverseIndicator()} starts, from the message's start.
     */
    public static final int INVERSE_INDICATOR_OFFSET = 37;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    private final TextView issueSubTypeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StockDirectoryMessage() {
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
     * Always 0
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
    }

    /**
     * NASDAQ OMX internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the NASDAQ execution system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the NASDAQ execution system.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Indicates Listing market or listing market tier for the issue
     *
     * @return the value, or null when the protocol declares none for {@link #marketCategoryRaw()}
     */
    public MarketCategory marketCategory() {
        return MarketCategory.get(marketCategoryRaw());
    }

    /**
     * Indicates Listing market or listing market tier for the issue
     *
     * @return the value as it was sent
     */
    public char marketCategoryRaw() {
        return (char) (buffer.getByte(offset + MARKET_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * For NASDAQ-listed issues, this field indicates when a firm is not in compliance with NASDAQ continued listing requirements.
     *
     * @return the value, or null when the protocol declares none for {@link #financialStatusIndicatorRaw()}
     */
    public FinancialStatusIndicator financialStatusIndicator() {
        return FinancialStatusIndicator.get(financialStatusIndicatorRaw());
    }

    /**
     * For NASDAQ-listed issues, this field indicates when a firm is not in compliance with NASDAQ continued listing requirements.
     *
     * @return the value as it was sent
     */
    public char financialStatusIndicatorRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_STATUS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Denotes the number of shares that represent a round lot for the issue
     *
     * @return the value
     */
    public long roundLotSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates if NASDAQ system limits order entry for issue
     *
     * @return the value, or null when the protocol declares none for {@link #roundLotsOnlyRaw()}
     */
    public RoundLotsOnly roundLotsOnly() {
        return RoundLotsOnly.get(roundLotsOnlyRaw());
    }

    /**
     * Indicates if NASDAQ system limits order entry for issue
     *
     * @return the value as it was sent
     */
    public char roundLotsOnlyRaw() {
        return (char) (buffer.getByte(offset + ROUND_LOTS_ONLY_OFFSET) & 0xFF);
    }

    /**
     * Identifies the security class for the issue as assigned by NASDAQ. See Appendix for allowable values.
     *
     * @return the value, or null when the protocol declares none for {@link #issueClassificationRaw()}
     */
    public IssueClassification issueClassification() {
        return IssueClassification.get(issueClassificationRaw());
    }

    /**
     * Identifies the security class for the issue as assigned by NASDAQ. See Appendix for allowable values.
     *
     * @return the value as it was sent
     */
    public char issueClassificationRaw() {
        return (char) (buffer.getByte(offset + ISSUE_CLASSIFICATION_OFFSET) & 0xFF);
    }

    /**
     * Identifies the security sub-type for the issue as assigned by NASDAQ. See Appendix for allowable values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSubType() {
        return issueSubTypeView.wrap(buffer, offset + ISSUE_SUB_TYPE_OFFSET);
    }

    /**
     * Identifies the security sub-type for the issue as assigned by NASDAQ. See Appendix for allowable values.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueSubTypeRaw() {
        return (Codec.getShortBE(buffer, offset + ISSUE_SUB_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Denotes if an issue or quoting participant record is set-up in NASDAQ systems in a live/production, test, or demo state. Please note that firms should only show live issues and quoting participants on public quotation displays.
     *
     * @return the value, or null when the protocol declares none for {@link #authenticityRaw()}
     */
    public Authenticity authenticity() {
        return Authenticity.get(authenticityRaw());
    }

    /**
     * Denotes if an issue or quoting participant record is set-up in NASDAQ systems in a live/production, test, or demo state. Please note that firms should only show live issues and quoting participants on public quotation displays.
     *
     * @return the value as it was sent
     */
    public char authenticityRaw() {
        return (char) (buffer.getByte(offset + AUTHENTICITY_OFFSET) & 0xFF);
    }

    /**
     * Indicates if a security is subject to mandatory close-out of short sales under SEC Rule 203(b)(3).
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleThresholdIndicatorRaw()}
     */
    public ShortSaleThresholdIndicator shortSaleThresholdIndicator() {
        return ShortSaleThresholdIndicator.get(shortSaleThresholdIndicatorRaw());
    }

    /**
     * Indicates if a security is subject to mandatory close-out of short sales under SEC Rule 203(b)(3).
     *
     * @return the value as it was sent
     */
    public char shortSaleThresholdIndicatorRaw() {
        return (char) (buffer.getByte(offset + SHORT_SALE_THRESHOLD_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the NASDAQ security is set up for IPO release. This field is intended to help NASDAQ market participant firms comply with FINRA Rule 5131(b).
     *
     * @return the value, or null when the protocol declares none for {@link #ipoFlagRaw()}
     */
    public IpoFlag ipoFlag() {
        return IpoFlag.get(ipoFlagRaw());
    }

    /**
     * Indicates if the NASDAQ security is set up for IPO release. This field is intended to help NASDAQ market participant firms comply with FINRA Rule 5131(b).
     *
     * @return the value as it was sent
     */
    public char ipoFlagRaw() {
        return (char) (buffer.getByte(offset + IPO_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates which Limit Up / Limit Down price band calculation parameter is to be used for the instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #luldReferencePriceTierRaw()}
     */
    public LuldReferencePriceTier luldReferencePriceTier() {
        return LuldReferencePriceTier.get(luldReferencePriceTierRaw());
    }

    /**
     * Indicates which Limit Up / Limit Down price band calculation parameter is to be used for the instrument.
     *
     * @return the value as it was sent
     */
    public char luldReferencePriceTierRaw() {
        return (char) (buffer.getByte(offset + LULD_REFERENCE_PRICE_TIER_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the security is an exchange traded product (ETP):
     *
     * @return the value, or null when the protocol declares none for {@link #etpFlagRaw()}
     */
    public EtpFlag etpFlag() {
        return EtpFlag.get(etpFlagRaw());
    }

    /**
     * Indicates whether the security is an exchange traded product (ETP):
     *
     * @return the value as it was sent
     */
    public char etpFlagRaw() {
        return (char) (buffer.getByte(offset + ETP_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Tracks the integral relationship of the ETP to the underlying index. Example: If the underlying Index increases by a value of 1 and the ETP’s Leverage factor is 3, indicates the ETF will increase/decrease (see Inverse) by 3. Note: Leverage Factor of 1 indicates the ETP is NOT leveraged. This field is used for LULD Tier I price band calculation purposes.
     *
     * @return the value
     */
    public long etpLeverageFactor() {
        return Codec.getIntBE(buffer, offset + ETP_LEVERAGE_FACTOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the directional relationship between the ETP and underlying index. Example: An ETP Leverage Factor of 3 and an Inverse value of ‘Y’ indicates the ETP will decrease by a value of 3.
     *
     * @return the value, or null when the protocol declares none for {@link #inverseIndicatorRaw()}
     */
    public InverseIndicator inverseIndicator() {
        return InverseIndicator.get(inverseIndicatorRaw());
    }

    /**
     * Indicates the directional relationship between the ETP and underlying index. Example: An ETP Leverage Factor of 3 and an Inverse value of ‘Y’ indicates the ETP will decrease by a value of 3.
     *
     * @return the value as it was sent
     */
    public char inverseIndicatorRaw() {
        return (char) (buffer.getByte(offset + INVERSE_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", stock=").append(stock());
        MarketCategory marketCategory = marketCategory();
        if (marketCategory == null) {
            builder.append(", marketCategory=").append(marketCategoryRaw());
        }
        else {
            builder.append(", marketCategory=").append(marketCategory.name());
        }
        FinancialStatusIndicator financialStatusIndicator = financialStatusIndicator();
        if (financialStatusIndicator == null) {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicatorRaw());
        }
        else {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicator.name());
        }
        builder.append(", roundLotSize=").append(roundLotSize());
        RoundLotsOnly roundLotsOnly = roundLotsOnly();
        if (roundLotsOnly == null) {
            builder.append(", roundLotsOnly=").append(roundLotsOnlyRaw());
        }
        else {
            builder.append(", roundLotsOnly=").append(roundLotsOnly.name());
        }
        IssueClassification issueClassification = issueClassification();
        if (issueClassification == null) {
            builder.append(", issueClassification=").append(issueClassificationRaw());
        }
        else {
            builder.append(", issueClassification=").append(issueClassification.name());
        }
        builder.append(", issueSubType=").append(issueSubType());
        Authenticity authenticity = authenticity();
        if (authenticity == null) {
            builder.append(", authenticity=").append(authenticityRaw());
        }
        else {
            builder.append(", authenticity=").append(authenticity.name());
        }
        ShortSaleThresholdIndicator shortSaleThresholdIndicator = shortSaleThresholdIndicator();
        if (shortSaleThresholdIndicator == null) {
            builder.append(", shortSaleThresholdIndicator=").append(shortSaleThresholdIndicatorRaw());
        }
        else {
            builder.append(", shortSaleThresholdIndicator=").append(shortSaleThresholdIndicator.name());
        }
        IpoFlag ipoFlag = ipoFlag();
        if (ipoFlag == null) {
            builder.append(", ipoFlag=").append(ipoFlagRaw());
        }
        else {
            builder.append(", ipoFlag=").append(ipoFlag.name());
        }
        LuldReferencePriceTier luldReferencePriceTier = luldReferencePriceTier();
        if (luldReferencePriceTier == null) {
            builder.append(", luldReferencePriceTier=").append(luldReferencePriceTierRaw());
        }
        else {
            builder.append(", luldReferencePriceTier=").append(luldReferencePriceTier.name());
        }
        EtpFlag etpFlag = etpFlag();
        if (etpFlag == null) {
            builder.append(", etpFlag=").append(etpFlagRaw());
        }
        else {
            builder.append(", etpFlag=").append(etpFlag.name());
        }
        builder.append(", etpLeverageFactor=").append(etpLeverageFactor());
        InverseIndicator inverseIndicator = inverseIndicator();
        if (inverseIndicator == null) {
            builder.append(", inverseIndicator=").append(inverseIndicatorRaw());
        }
        else {
            builder.append(", inverseIndicator=").append(inverseIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
