package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.messages.application;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.AuctionType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.ContraCapacity;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.ContraOrderType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.ContraStockLegShortSale;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.CrossType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.Iso;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.PriceProtection;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.PrimaryCapacity;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.PrimaryStockLegShortSale;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.Side;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Message;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.TextView;

/**
 * Represents the CrossOrderAcceptedMessage message from the Otto protocol.
 *
 * <p>
 * Acknowledges a valid New Cross Order. The Primary Side and Contra Side blocks of the document are carried as Primary and Contra prefixed fields.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossOrderAcceptedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Order Accepted Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 169;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 8;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 12;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 16;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 17;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 18;

    /**
     * Where {@link #auctionAllocPct()} starts, from the message's start.
     */
    public static final int AUCTION_ALLOC_PCT_OFFSET = 22;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 23;

    /**
     * Where {@link #iso()} starts, from the message's start.
     */
    public static final int ISO_OFFSET = 24;

    /**
     * Where {@link #priceProtection()} starts, from the message's start.
     */
    public static final int PRICE_PROTECTION_OFFSET = 25;

    /**
     * Where {@link #effectiveTime()} starts, from the message's start.
     */
    public static final int EFFECTIVE_TIME_OFFSET = 26;

    /**
     * Where {@link #disclosureMask()} starts, from the message's start.
     */
    public static final int DISCLOSURE_MASK_OFFSET = 34;

    /**
     * Where {@link #primaryOrderId()} starts, from the message's start.
     */
    public static final int PRIMARY_ORDER_ID_OFFSET = 35;

    /**
     * Where {@link #primaryClOrdId()} starts, from the message's start.
     */
    public static final int PRIMARY_CL_ORD_ID_OFFSET = 43;

    /**
     * Where {@link #primaryCmta()} starts, from the message's start.
     */
    public static final int PRIMARY_CMTA_OFFSET = 59;

    /**
     * Where {@link #primaryClearingAccount()} starts, from the message's start.
     */
    public static final int PRIMARY_CLEARING_ACCOUNT_OFFSET = 63;

    /**
     * Where {@link #primaryOccAccount()} starts, from the message's start.
     */
    public static final int PRIMARY_OCC_ACCOUNT_OFFSET = 67;

    /**
     * Where {@link #primaryCustAcct()} starts, from the message's start.
     */
    public static final int PRIMARY_CUST_ACCT_OFFSET = 71;

    /**
     * Where {@link #primaryPrice()} starts, from the message's start.
     */
    public static final int PRIMARY_PRICE_OFFSET = 81;

    /**
     * The decimal places of {@link #primaryPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PRIMARY_PRICE_DECIMALS = 6;

    /**
     * Where {@link #primaryQuantity()} starts, from the message's start.
     */
    public static final int PRIMARY_QUANTITY_OFFSET = 89;

    /**
     * Where {@link #primaryCapacity()} starts, from the message's start.
     */
    public static final int PRIMARY_CAPACITY_OFFSET = 93;

    /**
     * Where {@link #primaryPositionEffectMask()} starts, from the message's start.
     */
    public static final int PRIMARY_POSITION_EFFECT_MASK_OFFSET = 94;

    /**
     * Where {@link #primaryStockLegShortSale()} starts, from the message's start.
     */
    public static final int PRIMARY_STOCK_LEG_SHORT_SALE_OFFSET = 96;

    /**
     * Where {@link #primaryStockLegMpid()} starts, from the message's start.
     */
    public static final int PRIMARY_STOCK_LEG_MPID_OFFSET = 97;

    /**
     * Where {@link #contraOrderId()} starts, from the message's start.
     */
    public static final int CONTRA_ORDER_ID_OFFSET = 101;

    /**
     * Where {@link #contraClOrdId()} starts, from the message's start.
     */
    public static final int CONTRA_CL_ORD_ID_OFFSET = 109;

    /**
     * Where {@link #contraCmta()} starts, from the message's start.
     */
    public static final int CONTRA_CMTA_OFFSET = 125;

    /**
     * Where {@link #contraClearingAccount()} starts, from the message's start.
     */
    public static final int CONTRA_CLEARING_ACCOUNT_OFFSET = 129;

    /**
     * Where {@link #contraOccAccount()} starts, from the message's start.
     */
    public static final int CONTRA_OCC_ACCOUNT_OFFSET = 133;

    /**
     * Where {@link #contraCustAcct()} starts, from the message's start.
     */
    public static final int CONTRA_CUST_ACCT_OFFSET = 137;

    /**
     * Where {@link #contraOrderType()} starts, from the message's start.
     */
    public static final int CONTRA_ORDER_TYPE_OFFSET = 147;

    /**
     * Where {@link #contraPrice()} starts, from the message's start.
     */
    public static final int CONTRA_PRICE_OFFSET = 148;

    /**
     * The decimal places of {@link #contraPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONTRA_PRICE_DECIMALS = 6;

    /**
     * Where {@link #contraQuantity()} starts, from the message's start.
     */
    public static final int CONTRA_QUANTITY_OFFSET = 156;

    /**
     * Where {@link #contraCapacity()} starts, from the message's start.
     */
    public static final int CONTRA_CAPACITY_OFFSET = 160;

    /**
     * Where {@link #contraPositionEffectMask()} starts, from the message's start.
     */
    public static final int CONTRA_POSITION_EFFECT_MASK_OFFSET = 161;

    /**
     * Where {@link #contraStockLegShortSale()} starts, from the message's start.
     */
    public static final int CONTRA_STOCK_LEG_SHORT_SALE_OFFSET = 163;

    /**
     * Where {@link #contraStockLegMpid()} starts, from the message's start.
     */
    public static final int CONTRA_STOCK_LEG_MPID_OFFSET = 164;

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView primaryClOrdIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView primaryClearingAccountView = new TextView(4, (byte) ' ', false, true);

    private final TextView primaryCustAcctView = new TextView(10, (byte) ' ', false, true);

    private final TextView primaryStockLegMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView contraClOrdIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView contraClearingAccountView = new TextView(4, (byte) ' ', false, true);

    private final TextView contraCustAcctView = new TextView(10, (byte) ' ', false, true);

    private final TextView contraStockLegMpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossOrderAcceptedMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Instrument ID, as specified by Option Directory notifications
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A=Auction, Q=QCC, C=CCC
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * A=Auction, Q=QCC, C=CCC
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * See Auction Type Field
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * See Auction Type Field
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Auction being responded. 0 if this order is not an auction response.
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntBE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Allocation percentage 0 &lt;= n &lt;= 40. 0 for Simple and Complex Solicitation.
     *
     * @return the value
     */
    public short auctionAllocPct() {
        return (short) (buffer.getByte(offset + AUCTION_ALLOC_PCT_OFFSET) & 0xFF);
    }

    /**
     * B=Buy, S=Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * B=Buy, S=Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * N=Not ISO, I=ISO
     *
     * @return the value, or null when the protocol declares none for {@link #isoRaw()}
     */
    public Iso iso() {
        return Iso.get(isoRaw());
    }

    /**
     * N=Not ISO, I=ISO
     *
     * @return the value as it was sent
     */
    public char isoRaw() {
        return (char) (buffer.getByte(offset + ISO_OFFSET) & 0xFF);
    }

    /**
     * L=Local Market, N=National Market
     *
     * @return the value, or null when the protocol declares none for {@link #priceProtectionRaw()}
     */
    public PriceProtection priceProtection() {
        return PriceProtection.get(priceProtectionRaw());
    }

    /**
     * L=Local Market, N=National Market
     *
     * @return the value as it was sent
     */
    public char priceProtectionRaw() {
        return (char) (buffer.getByte(offset + PRICE_PROTECTION_OFFSET) & 0xFF);
    }

    /**
     * Agreed upon time for the stopped price. UTC time in milliseconds.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long effectiveTime() {
        return Codec.getLongBE(buffer, offset + EFFECTIVE_TIME_OFFSET);
    }

    /**
     * See Disclosure Mask Field (bits 0-5: Firm, Clearing Account, CMTA Account, Side, Price, Quantity; a set bit makes the attribute visible)
     *
     * @return the value
     */
    public short disclosureMask() {
        return (short) (buffer.getByte(offset + DISCLOSURE_MASK_OFFSET) & 0xFF);
    }

    /**
     * Day-unique Order identifier assigned by exchange
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long primaryOrderId() {
        return Codec.getLongBE(buffer, offset + PRIMARY_ORDER_ID_OFFSET);
    }

    /**
     * See Client Order Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView primaryClOrdId() {
        return primaryClOrdIdView.wrap(buffer, offset + PRIMARY_CL_ORD_ID_OFFSET);
    }

    /**
     * CMTA
     *
     * @return the value
     */
    public long primaryCmta() {
        return Codec.getIntBE(buffer, offset + PRIMARY_CMTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sub-account/MM Identifier at the registered exchange; all four characters will be provided to OCC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView primaryClearingAccount() {
        return primaryClearingAccountView.wrap(buffer, offset + PRIMARY_CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Sub-account/MM Identifier at the registered exchange; all four characters will be provided to OCC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long primaryClearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + PRIMARY_CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * OCC # to use for clearing (give up)
     *
     * @return the value
     */
    public long primaryOccAccount() {
        return Codec.getIntBE(buffer, offset + PRIMARY_OCC_ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Account on the customer system (pass-through)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView primaryCustAcct() {
        return primaryCustAcctView.wrap(buffer, offset + PRIMARY_CUST_ACCT_OFFSET);
    }

    /**
     * Limit price. Primary Side of a Cross order cannot be Market.
     *
     * @return the raw integer, the value times ten to the power of PRIMARY_PRICE_DECIMALS
     */
    public long primaryPrice() {
        return Codec.getLongBE(buffer, offset + PRIMARY_PRICE_OFFSET);
    }

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long primaryQuantity() {
        return Codec.getIntBE(buffer, offset + PRIMARY_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * See Order Capacity Field
     *
     * @return the value, or null when the protocol declares none for {@link #primaryCapacityRaw()}
     */
    public PrimaryCapacity primaryCapacity() {
        return PrimaryCapacity.get(primaryCapacityRaw());
    }

    /**
     * See Order Capacity Field
     *
     * @return the value as it was sent
     */
    public char primaryCapacityRaw() {
        return (char) (buffer.getByte(offset + PRIMARY_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * See Position Effect Mask Field
     *
     * @return the value
     */
    public int primaryPositionEffectMask() {
        return Codec.getShortBE(buffer, offset + PRIMARY_POSITION_EFFECT_MASK_OFFSET) & 0xFFFF;
    }

    /**
     * N=Not Applicable, H=Sell Short, E=Sell Short Exempt. If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
     *
     * @return the value, or null when the protocol declares none for {@link #primaryStockLegShortSaleRaw()}
     */
    public PrimaryStockLegShortSale primaryStockLegShortSale() {
        return PrimaryStockLegShortSale.get(primaryStockLegShortSaleRaw());
    }

    /**
     * N=Not Applicable, H=Sell Short, E=Sell Short Exempt. If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
     *
     * @return the value as it was sent
     */
    public char primaryStockLegShortSaleRaw() {
        return (char) (buffer.getByte(offset + PRIMARY_STOCK_LEG_SHORT_SALE_OFFSET) & 0xFF);
    }

    /**
     * Give-up for the stock leg
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView primaryStockLegMpid() {
        return primaryStockLegMpidView.wrap(buffer, offset + PRIMARY_STOCK_LEG_MPID_OFFSET);
    }

    /**
     * Give-up for the stock leg
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long primaryStockLegMpidRaw() {
        return (Codec.getIntBE(buffer, offset + PRIMARY_STOCK_LEG_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Day-unique Order identifier assigned by exchange
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long contraOrderId() {
        return Codec.getLongBE(buffer, offset + CONTRA_ORDER_ID_OFFSET);
    }

    /**
     * See Client Order Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraClOrdId() {
        return contraClOrdIdView.wrap(buffer, offset + CONTRA_CL_ORD_ID_OFFSET);
    }

    /**
     * CMTA
     *
     * @return the value
     */
    public long contraCmta() {
        return Codec.getIntBE(buffer, offset + CONTRA_CMTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sub-account/MM Identifier at the registered exchange; all four characters will be provided to OCC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraClearingAccount() {
        return contraClearingAccountView.wrap(buffer, offset + CONTRA_CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Sub-account/MM Identifier at the registered exchange; all four characters will be provided to OCC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraClearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * OCC # to use for clearing (give up)
     *
     * @return the value
     */
    public long contraOccAccount() {
        return Codec.getIntBE(buffer, offset + CONTRA_OCC_ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Account on the customer system (pass-through)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraCustAcct() {
        return contraCustAcctView.wrap(buffer, offset + CONTRA_CUST_ACCT_OFFSET);
    }

    /**
     * L=Limit, M=Market
     *
     * @return the value, or null when the protocol declares none for {@link #contraOrderTypeRaw()}
     */
    public ContraOrderType contraOrderType() {
        return ContraOrderType.get(contraOrderTypeRaw());
    }

    /**
     * L=Limit, M=Market
     *
     * @return the value as it was sent
     */
    public char contraOrderTypeRaw() {
        return (char) (buffer.getByte(offset + CONTRA_ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Limit price. Should be set to 0 if Order Type = M.
     *
     * @return the raw integer, the value times ten to the power of CONTRA_PRICE_DECIMALS
     */
    public long contraPrice() {
        return Codec.getLongBE(buffer, offset + CONTRA_PRICE_OFFSET);
    }

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long contraQuantity() {
        return Codec.getIntBE(buffer, offset + CONTRA_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * See Order Capacity Field
     *
     * @return the value, or null when the protocol declares none for {@link #contraCapacityRaw()}
     */
    public ContraCapacity contraCapacity() {
        return ContraCapacity.get(contraCapacityRaw());
    }

    /**
     * See Order Capacity Field
     *
     * @return the value as it was sent
     */
    public char contraCapacityRaw() {
        return (char) (buffer.getByte(offset + CONTRA_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * See Position Effect Mask Field
     *
     * @return the value
     */
    public int contraPositionEffectMask() {
        return Codec.getShortBE(buffer, offset + CONTRA_POSITION_EFFECT_MASK_OFFSET) & 0xFFFF;
    }

    /**
     * N=Not Applicable, H=Sell Short, E=Sell Short Exempt. If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
     *
     * @return the value, or null when the protocol declares none for {@link #contraStockLegShortSaleRaw()}
     */
    public ContraStockLegShortSale contraStockLegShortSale() {
        return ContraStockLegShortSale.get(contraStockLegShortSaleRaw());
    }

    /**
     * N=Not Applicable, H=Sell Short, E=Sell Short Exempt. If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
     *
     * @return the value as it was sent
     */
    public char contraStockLegShortSaleRaw() {
        return (char) (buffer.getByte(offset + CONTRA_STOCK_LEG_SHORT_SALE_OFFSET) & 0xFF);
    }

    /**
     * Give-up for the stock leg
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraStockLegMpid() {
        return contraStockLegMpidView.wrap(buffer, offset + CONTRA_STOCK_LEG_MPID_OFFSET);
    }

    /**
     * Give-up for the stock leg
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraStockLegMpidRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_STOCK_LEG_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", firmId=").append(firmId());
        builder.append(", instrumentId=").append(instrumentId());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", auctionId=").append(auctionId());
        builder.append(", auctionAllocPct=").append(auctionAllocPct());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        Iso iso = iso();
        if (iso == null) {
            builder.append(", iso=").append(isoRaw());
        }
        else {
            builder.append(", iso=").append(iso.name());
        }
        PriceProtection priceProtection = priceProtection();
        if (priceProtection == null) {
            builder.append(", priceProtection=").append(priceProtectionRaw());
        }
        else {
            builder.append(", priceProtection=").append(priceProtection.name());
        }
        builder.append(", effectiveTime=").append(Long.toUnsignedString(effectiveTime()));
        builder.append(", disclosureMask=").append(disclosureMask());
        builder.append(", primaryOrderId=").append(Long.toUnsignedString(primaryOrderId()));
        builder.append(", primaryClOrdId=").append(primaryClOrdId());
        builder.append(", primaryCmta=").append(primaryCmta());
        builder.append(", primaryClearingAccount=").append(primaryClearingAccount());
        builder.append(", primaryOccAccount=").append(primaryOccAccount());
        builder.append(", primaryCustAcct=").append(primaryCustAcct());
        builder.append(", primaryPrice=").append(primaryPrice());
        builder.append(", primaryQuantity=").append(primaryQuantity());
        PrimaryCapacity primaryCapacity = primaryCapacity();
        if (primaryCapacity == null) {
            builder.append(", primaryCapacity=").append(primaryCapacityRaw());
        }
        else {
            builder.append(", primaryCapacity=").append(primaryCapacity.name());
        }
        builder.append(", primaryPositionEffectMask=").append(primaryPositionEffectMask());
        PrimaryStockLegShortSale primaryStockLegShortSale = primaryStockLegShortSale();
        if (primaryStockLegShortSale == null) {
            builder.append(", primaryStockLegShortSale=").append(primaryStockLegShortSaleRaw());
        }
        else {
            builder.append(", primaryStockLegShortSale=").append(primaryStockLegShortSale.name());
        }
        builder.append(", primaryStockLegMpid=").append(primaryStockLegMpid());
        builder.append(", contraOrderId=").append(Long.toUnsignedString(contraOrderId()));
        builder.append(", contraClOrdId=").append(contraClOrdId());
        builder.append(", contraCmta=").append(contraCmta());
        builder.append(", contraClearingAccount=").append(contraClearingAccount());
        builder.append(", contraOccAccount=").append(contraOccAccount());
        builder.append(", contraCustAcct=").append(contraCustAcct());
        ContraOrderType contraOrderType = contraOrderType();
        if (contraOrderType == null) {
            builder.append(", contraOrderType=").append(contraOrderTypeRaw());
        }
        else {
            builder.append(", contraOrderType=").append(contraOrderType.name());
        }
        builder.append(", contraPrice=").append(contraPrice());
        builder.append(", contraQuantity=").append(contraQuantity());
        ContraCapacity contraCapacity = contraCapacity();
        if (contraCapacity == null) {
            builder.append(", contraCapacity=").append(contraCapacityRaw());
        }
        else {
            builder.append(", contraCapacity=").append(contraCapacity.name());
        }
        builder.append(", contraPositionEffectMask=").append(contraPositionEffectMask());
        ContraStockLegShortSale contraStockLegShortSale = contraStockLegShortSale();
        if (contraStockLegShortSale == null) {
            builder.append(", contraStockLegShortSale=").append(contraStockLegShortSaleRaw());
        }
        else {
            builder.append(", contraStockLegShortSale=").append(contraStockLegShortSale.name());
        }
        builder.append(", contraStockLegMpid=").append(contraStockLegMpid());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
