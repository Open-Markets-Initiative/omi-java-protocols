package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.AuctionType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.ContraCapacity;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.ContraOrderType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.ContraStockCapacity;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.ContraStockLegShortSale;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.CrossType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.Iso;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.PriceProtection;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.PrimaryCapacity;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.PrimaryStockCapacity;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.PrimaryStockLegShortSale;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums.Side;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.Message;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.TextView;

/**
 * Represents the NewCrossOrderMessage message from the Otto protocol.
 *
 * <p>
 * Cross Order message allows specifying two opposite sides to trade against each other. The primary side of the order is exposed in an auction if CrossType is set to A (Auction).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewCrossOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Cross Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 142;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 8;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 9;

    /**
     * Where {@link #auctionAllocPct()} starts, from the message's start.
     */
    public static final int AUCTION_ALLOC_PCT_OFFSET = 10;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 11;

    /**
     * Where {@link #iso()} starts, from the message's start.
     */
    public static final int ISO_OFFSET = 12;

    /**
     * Where {@link #priceProtection()} starts, from the message's start.
     */
    public static final int PRICE_PROTECTION_OFFSET = 13;

    /**
     * Where {@link #effectiveTime()} starts, from the message's start.
     */
    public static final int EFFECTIVE_TIME_OFFSET = 14;

    /**
     * Where {@link #disclosureMask()} starts, from the message's start.
     */
    public static final int DISCLOSURE_MASK_OFFSET = 22;

    /**
     * Where {@link #primaryClOrdId()} starts, from the message's start.
     */
    public static final int PRIMARY_CL_ORD_ID_OFFSET = 23;

    /**
     * Where {@link #primaryCmta()} starts, from the message's start.
     */
    public static final int PRIMARY_CMTA_OFFSET = 39;

    /**
     * Where {@link #primaryClearingAccount()} starts, from the message's start.
     */
    public static final int PRIMARY_CLEARING_ACCOUNT_OFFSET = 43;

    /**
     * Where {@link #primaryOccAccount()} starts, from the message's start.
     */
    public static final int PRIMARY_OCC_ACCOUNT_OFFSET = 47;

    /**
     * Where {@link #primaryCustAcct()} starts, from the message's start.
     */
    public static final int PRIMARY_CUST_ACCT_OFFSET = 51;

    /**
     * Where {@link #primaryPrice()} starts, from the message's start.
     */
    public static final int PRIMARY_PRICE_OFFSET = 61;

    /**
     * The decimal places of {@link #primaryPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PRIMARY_PRICE_DECIMALS = 6;

    /**
     * Where {@link #primaryQuantity()} starts, from the message's start.
     */
    public static final int PRIMARY_QUANTITY_OFFSET = 69;

    /**
     * Where {@link #primaryCapacity()} starts, from the message's start.
     */
    public static final int PRIMARY_CAPACITY_OFFSET = 73;

    /**
     * Where {@link #primaryPositionEffectMask()} starts, from the message's start.
     */
    public static final int PRIMARY_POSITION_EFFECT_MASK_OFFSET = 74;

    /**
     * Where {@link #primaryStockLegShortSale()} starts, from the message's start.
     */
    public static final int PRIMARY_STOCK_LEG_SHORT_SALE_OFFSET = 76;

    /**
     * Where {@link #primaryStockLegMpid()} starts, from the message's start.
     */
    public static final int PRIMARY_STOCK_LEG_MPID_OFFSET = 77;

    /**
     * Where {@link #primaryStockCapacity()} starts, from the message's start.
     */
    public static final int PRIMARY_STOCK_CAPACITY_OFFSET = 81;

    /**
     * Where {@link #contraClOrdId()} starts, from the message's start.
     */
    public static final int CONTRA_CL_ORD_ID_OFFSET = 82;

    /**
     * Where {@link #contraCmta()} starts, from the message's start.
     */
    public static final int CONTRA_CMTA_OFFSET = 98;

    /**
     * Where {@link #contraClearingAccount()} starts, from the message's start.
     */
    public static final int CONTRA_CLEARING_ACCOUNT_OFFSET = 102;

    /**
     * Where {@link #contraOccAccount()} starts, from the message's start.
     */
    public static final int CONTRA_OCC_ACCOUNT_OFFSET = 106;

    /**
     * Where {@link #contraCustAcct()} starts, from the message's start.
     */
    public static final int CONTRA_CUST_ACCT_OFFSET = 110;

    /**
     * Where {@link #contraOrderType()} starts, from the message's start.
     */
    public static final int CONTRA_ORDER_TYPE_OFFSET = 120;

    /**
     * Where {@link #contraPrice()} starts, from the message's start.
     */
    public static final int CONTRA_PRICE_OFFSET = 121;

    /**
     * The decimal places of {@link #contraPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONTRA_PRICE_DECIMALS = 6;

    /**
     * Where {@link #contraQuantity()} starts, from the message's start.
     */
    public static final int CONTRA_QUANTITY_OFFSET = 129;

    /**
     * Where {@link #contraCapacity()} starts, from the message's start.
     */
    public static final int CONTRA_CAPACITY_OFFSET = 133;

    /**
     * Where {@link #contraPositionEffectMask()} starts, from the message's start.
     */
    public static final int CONTRA_POSITION_EFFECT_MASK_OFFSET = 134;

    /**
     * Where {@link #contraStockLegShortSale()} starts, from the message's start.
     */
    public static final int CONTRA_STOCK_LEG_SHORT_SALE_OFFSET = 136;

    /**
     * Where {@link #contraStockLegMpid()} starts, from the message's start.
     */
    public static final int CONTRA_STOCK_LEG_MPID_OFFSET = 137;

    /**
     * Where {@link #contraStockCapacity()} starts, from the message's start.
     */
    public static final int CONTRA_STOCK_CAPACITY_OFFSET = 141;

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
    public NewCrossOrderMessage() {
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
     * See Auction Type Field
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * See Auction Type Field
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
     * Order Allocation percentage 0 &lt;= n &lt;= 40. 0 for Simple and Complex Solicitation.
     *
     * @return the value
     */
    public short auctionAllocPct() {
        return (short) (buffer.getByte(offset + AUCTION_ALLOC_PCT_OFFSET) & 0xFF);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Iso
     *
     * @return the value, or null when the protocol declares none for {@link #isoRaw()}
     */
    public Iso iso() {
        return Iso.get(isoRaw());
    }

    /**
     * Iso
     *
     * @return the value as it was sent
     */
    public char isoRaw() {
        return (char) (buffer.getByte(offset + ISO_OFFSET) & 0xFF);
    }

    /**
     * Price Protection
     *
     * @return the value, or null when the protocol declares none for {@link #priceProtectionRaw()}
     */
    public PriceProtection priceProtection() {
        return PriceProtection.get(priceProtectionRaw());
    }

    /**
     * Price Protection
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
     * See Disclosure Mask Field
     *
     * @return the value
     */
    public short disclosureMask() {
        return (short) (buffer.getByte(offset + DISCLOSURE_MASK_OFFSET) & 0xFF);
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
     * Sub-account/MM Identifier at the registered exchange - all four characters will be provided to OCC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView primaryClearingAccount() {
        return primaryClearingAccountView.wrap(buffer, offset + PRIMARY_CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Sub-account/MM Identifier at the registered exchange - all four characters will be provided to OCC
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
     * If this is a multi-leg order for a stock combo where stock leg is to sell StockLegShortSale may be set to H or E. In all other cases value N should be used.
     *
     * @return the value, or null when the protocol declares none for {@link #primaryStockLegShortSaleRaw()}
     */
    public PrimaryStockLegShortSale primaryStockLegShortSale() {
        return PrimaryStockLegShortSale.get(primaryStockLegShortSaleRaw());
    }

    /**
     * If this is a multi-leg order for a stock combo where stock leg is to sell StockLegShortSale may be set to H or E. In all other cases value N should be used.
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
     * Primary Stock Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #primaryStockCapacityRaw()}
     */
    public PrimaryStockCapacity primaryStockCapacity() {
        return PrimaryStockCapacity.get(primaryStockCapacityRaw());
    }

    /**
     * Primary Stock Capacity
     *
     * @return the value as it was sent
     */
    public char primaryStockCapacityRaw() {
        return (char) (buffer.getByte(offset + PRIMARY_STOCK_CAPACITY_OFFSET) & 0xFF);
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
     * Sub-account/MM Identifier at the registered exchange - all four characters will be provided to OCC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraClearingAccount() {
        return contraClearingAccountView.wrap(buffer, offset + CONTRA_CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Sub-account/MM Identifier at the registered exchange - all four characters will be provided to OCC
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
     * Contra Order Type
     *
     * @return the value, or null when the protocol declares none for {@link #contraOrderTypeRaw()}
     */
    public ContraOrderType contraOrderType() {
        return ContraOrderType.get(contraOrderTypeRaw());
    }

    /**
     * Contra Order Type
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
     * If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
     *
     * @return the value, or null when the protocol declares none for {@link #contraStockLegShortSaleRaw()}
     */
    public ContraStockLegShortSale contraStockLegShortSale() {
        return ContraStockLegShortSale.get(contraStockLegShortSaleRaw());
    }

    /**
     * If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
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

    /**
     * Contra Stock Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #contraStockCapacityRaw()}
     */
    public ContraStockCapacity contraStockCapacity() {
        return ContraStockCapacity.get(contraStockCapacityRaw());
    }

    /**
     * Contra Stock Capacity
     *
     * @return the value as it was sent
     */
    public char contraStockCapacityRaw() {
        return (char) (buffer.getByte(offset + CONTRA_STOCK_CAPACITY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("firmId=").append(firmId());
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
        PrimaryStockCapacity primaryStockCapacity = primaryStockCapacity();
        if (primaryStockCapacity == null) {
            builder.append(", primaryStockCapacity=").append(primaryStockCapacityRaw());
        }
        else {
            builder.append(", primaryStockCapacity=").append(primaryStockCapacity.name());
        }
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
        ContraStockCapacity contraStockCapacity = contraStockCapacity();
        if (contraStockCapacity == null) {
            builder.append(", contraStockCapacity=").append(contraStockCapacityRaw());
        }
        else {
            builder.append(", contraStockCapacity=").append(contraStockCapacity.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
