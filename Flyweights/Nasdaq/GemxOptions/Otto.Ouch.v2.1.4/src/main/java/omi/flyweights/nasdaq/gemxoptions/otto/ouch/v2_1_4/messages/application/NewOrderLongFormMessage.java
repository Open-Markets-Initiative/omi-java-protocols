package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.messages.application;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.AloInst;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.AuctionType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.Capacity;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.DisplayMethod;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.DisplayWhen;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.FlashInst;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.Iso;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.OrderType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.PersistInst;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.PriceProtection;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.Side;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.StockLegShortSale;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.Tif;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.types.Message;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.types.TextView;

/**
 * Represents the NewOrderLongFormMessage message from the Otto protocol.
 *
 * <p>
 * Long form of the New Order request provides full flexibility of configuring order attributes:
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderLongFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Long Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 95;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #cmta()} starts, from the message's start.
     */
    public static final int CMTA_OFFSET = 24;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 28;

    /**
     * Where {@link #occAccount()} starts, from the message's start.
     */
    public static final int OCC_ACCOUNT_OFFSET = 32;

    /**
     * Where {@link #custAcct()} starts, from the message's start.
     */
    public static final int CUST_ACCT_OFFSET = 36;

    /**
     * Where {@link #preferredParty()} starts, from the message's start.
     */
    public static final int PREFERRED_PARTY_OFFSET = 46;

    /**
     * Where {@link #aloInst()} starts, from the message's start.
     */
    public static final int ALO_INST_OFFSET = 49;

    /**
     * Where {@link #iso()} starts, from the message's start.
     */
    public static final int ISO_OFFSET = 50;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 51;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 52;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 53;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 61;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 65;

    /**
     * Where {@link #tif()} starts, from the message's start.
     */
    public static final int TIF_OFFSET = 69;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 70;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 71;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 72;

    /**
     * Where {@link #flashInst()} starts, from the message's start.
     */
    public static final int FLASH_INST_OFFSET = 76;

    /**
     * Where {@link #disclosureMask()} starts, from the message's start.
     */
    public static final int DISCLOSURE_MASK_OFFSET = 77;

    /**
     * Where {@link #priceProtection()} starts, from the message's start.
     */
    public static final int PRICE_PROTECTION_OFFSET = 78;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 79;

    /**
     * Where {@link #displayWhen()} starts, from the message's start.
     */
    public static final int DISPLAY_WHEN_OFFSET = 81;

    /**
     * Where {@link #displayMethod()} starts, from the message's start.
     */
    public static final int DISPLAY_METHOD_OFFSET = 82;

    /**
     * Where {@link #displayLowQty()} starts, from the message's start.
     */
    public static final int DISPLAY_LOW_QTY_OFFSET = 83;

    /**
     * Where {@link #displayHighQty()} starts, from the message's start.
     */
    public static final int DISPLAY_HIGH_QTY_OFFSET = 85;

    /**
     * Where {@link #positionEffectMask()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_MASK_OFFSET = 87;

    /**
     * Where {@link #stockLegShortSale()} starts, from the message's start.
     */
    public static final int STOCK_LEG_SHORT_SALE_OFFSET = 89;

    /**
     * Where {@link #stockLegMpid()} starts, from the message's start.
     */
    public static final int STOCK_LEG_MPID_OFFSET = 90;

    /**
     * Where {@link #persistInst()} starts, from the message's start.
     */
    public static final int PERSIST_INST_OFFSET = 94;

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView clOrdIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) ' ', false, true);

    private final TextView custAcctView = new TextView(10, (byte) ' ', false, true);

    private final TextView preferredPartyView = new TextView(3, (byte) ' ', false, true);

    private final TextView stockLegMpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderLongFormMessage() {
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
     * See Client Order Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * CMTA
     *
     * @return the value
     */
    public long cmta() {
        return Codec.getIntBE(buffer, offset + CMTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sub-account/MM Identifier at the registered exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Sub-account/MM Identifier at the registered exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * OCC # to use for clearing (give up)
     *
     * @return the value
     */
    public long occAccount() {
        return Codec.getIntBE(buffer, offset + OCC_ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Account on the customer system (pass-through)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView custAcct() {
        return custAcctView.wrap(buffer, offset + CUST_ACCT_OFFSET);
    }

    /**
     * IFI of the preferred Market Maker. Blank if none.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView preferredParty() {
        return preferredPartyView.wrap(buffer, offset + PREFERRED_PARTY_OFFSET);
    }

    /**
     * IFI of the preferred Market Maker. Blank if none.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long preferredPartyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PREFERRED_PARTY_OFFSET);
    }

    /**
     * N=Not ALO, R=Re-price, C=Cancel
     *
     * @return the value, or null when the protocol declares none for {@link #aloInstRaw()}
     */
    public AloInst aloInst() {
        return AloInst.get(aloInstRaw());
    }

    /**
     * N=Not ALO, R=Re-price, C=Cancel
     *
     * @return the value as it was sent
     */
    public char aloInstRaw() {
        return (char) (buffer.getByte(offset + ALO_INST_OFFSET) & 0xFF);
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
     * L=Limit, M=Market
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * L=Limit, M=Market
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Limit price. Should be set to 0 if Order Type = M.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 0 or Quantity
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntBE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * See Time in Force Field (TIF)
     *
     * @return the value, or null when the protocol declares none for {@link #tifRaw()}
     */
    public Tif tif() {
        return Tif.get(tifRaw());
    }

    /**
     * See Time in Force Field (TIF)
     *
     * @return the value as it was sent
     */
    public char tifRaw() {
        return (char) (buffer.getByte(offset + TIF_OFFSET) & 0xFF);
    }

    /**
     * See Order Capacity Field
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * See Order Capacity Field
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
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
     * Auction (DNF) - Only non-customer orders can opt out of Flash Auction This instruction is ignored for complex orders
     *
     * @return the value, or null when the protocol declares none for {@link #flashInstRaw()}
     */
    public FlashInst flashInst() {
        return FlashInst.get(flashInstRaw());
    }

    /**
     * Auction (DNF) - Only non-customer orders can opt out of Flash Auction This instruction is ignored for complex orders
     *
     * @return the value as it was sent
     */
    public char flashInstRaw() {
        return (char) (buffer.getByte(offset + FLASH_INST_OFFSET) & 0xFF);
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
     * Initial Display Quantity
     *
     * @return the value
     */
    public int displayQty() {
        return Codec.getShortBE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFF;
    }

    /**
     * I=Immediate, E=Exhaust, N=N/A
     *
     * @return the value, or null when the protocol declares none for {@link #displayWhenRaw()}
     */
    public DisplayWhen displayWhen() {
        return DisplayWhen.get(displayWhenRaw());
    }

    /**
     * I=Immediate, E=Exhaust, N=N/A
     *
     * @return the value as it was sent
     */
    public char displayWhenRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_WHEN_OFFSET) & 0xFF);
    }

    /**
     * I=Initial, R=Random, N=None
     *
     * @return the value, or null when the protocol declares none for {@link #displayMethodRaw()}
     */
    public DisplayMethod displayMethod() {
        return DisplayMethod.get(displayMethodRaw());
    }

    /**
     * I=Initial, R=Random, N=None
     *
     * @return the value as it was sent
     */
    public char displayMethodRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_METHOD_OFFSET) & 0xFF);
    }

    /**
     * If DisplayMethod = Random
     *
     * @return the value
     */
    public int displayLowQty() {
        return Codec.getShortBE(buffer, offset + DISPLAY_LOW_QTY_OFFSET) & 0xFFFF;
    }

    /**
     * If DisplayMethod = Random
     *
     * @return the value
     */
    public int displayHighQty() {
        return Codec.getShortBE(buffer, offset + DISPLAY_HIGH_QTY_OFFSET) & 0xFFFF;
    }

    /**
     * See Position Effect Mask Field
     *
     * @return the value
     */
    public int positionEffectMask() {
        return Codec.getShortBE(buffer, offset + POSITION_EFFECT_MASK_OFFSET) & 0xFFFF;
    }

    /**
     * If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
     *
     * @return the value, or null when the protocol declares none for {@link #stockLegShortSaleRaw()}
     */
    public StockLegShortSale stockLegShortSale() {
        return StockLegShortSale.get(stockLegShortSaleRaw());
    }

    /**
     * If this is a multi-leg order for a stock combo where stock leg is on the Sell side StockLegShortSale may be set to H or E. In all other cases value N should be used.
     *
     * @return the value as it was sent
     */
    public char stockLegShortSaleRaw() {
        return (char) (buffer.getByte(offset + STOCK_LEG_SHORT_SALE_OFFSET) & 0xFF);
    }

    /**
     * Give-up for the stock leg
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockLegMpid() {
        return stockLegMpidView.wrap(buffer, offset + STOCK_LEG_MPID_OFFSET);
    }

    /**
     * Give-up for the stock leg
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockLegMpidRaw() {
        return (Codec.getIntBE(buffer, offset + STOCK_LEG_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * N=Do not persist, P=Persist (Reinstate on System Failure)
     *
     * @return the value, or null when the protocol declares none for {@link #persistInstRaw()}
     */
    public PersistInst persistInst() {
        return PersistInst.get(persistInstRaw());
    }

    /**
     * N=Do not persist, P=Persist (Reinstate on System Failure)
     *
     * @return the value as it was sent
     */
    public char persistInstRaw() {
        return (char) (buffer.getByte(offset + PERSIST_INST_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("firmId=").append(firmId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", cmta=").append(cmta());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", occAccount=").append(occAccount());
        builder.append(", custAcct=").append(custAcct());
        builder.append(", preferredParty=").append(preferredParty());
        AloInst aloInst = aloInst();
        if (aloInst == null) {
            builder.append(", aloInst=").append(aloInstRaw());
        }
        else {
            builder.append(", aloInst=").append(aloInst.name());
        }
        Iso iso = iso();
        if (iso == null) {
            builder.append(", iso=").append(isoRaw());
        }
        else {
            builder.append(", iso=").append(iso.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        builder.append(", minQty=").append(minQty());
        Tif tif = tif();
        if (tif == null) {
            builder.append(", tif=").append(tifRaw());
        }
        else {
            builder.append(", tif=").append(tif.name());
        }
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", auctionId=").append(auctionId());
        FlashInst flashInst = flashInst();
        if (flashInst == null) {
            builder.append(", flashInst=").append(flashInstRaw());
        }
        else {
            builder.append(", flashInst=").append(flashInst.name());
        }
        builder.append(", disclosureMask=").append(disclosureMask());
        PriceProtection priceProtection = priceProtection();
        if (priceProtection == null) {
            builder.append(", priceProtection=").append(priceProtectionRaw());
        }
        else {
            builder.append(", priceProtection=").append(priceProtection.name());
        }
        builder.append(", displayQty=").append(displayQty());
        DisplayWhen displayWhen = displayWhen();
        if (displayWhen == null) {
            builder.append(", displayWhen=").append(displayWhenRaw());
        }
        else {
            builder.append(", displayWhen=").append(displayWhen.name());
        }
        DisplayMethod displayMethod = displayMethod();
        if (displayMethod == null) {
            builder.append(", displayMethod=").append(displayMethodRaw());
        }
        else {
            builder.append(", displayMethod=").append(displayMethod.name());
        }
        builder.append(", displayLowQty=").append(displayLowQty());
        builder.append(", displayHighQty=").append(displayHighQty());
        builder.append(", positionEffectMask=").append(positionEffectMask());
        StockLegShortSale stockLegShortSale = stockLegShortSale();
        if (stockLegShortSale == null) {
            builder.append(", stockLegShortSale=").append(stockLegShortSaleRaw());
        }
        else {
            builder.append(", stockLegShortSale=").append(stockLegShortSale.name());
        }
        builder.append(", stockLegMpid=").append(stockLegMpid());
        PersistInst persistInst = persistInst();
        if (persistInst == null) {
            builder.append(", persistInst=").append(persistInstRaw());
        }
        else {
            builder.append(", persistInst=").append(persistInst.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
