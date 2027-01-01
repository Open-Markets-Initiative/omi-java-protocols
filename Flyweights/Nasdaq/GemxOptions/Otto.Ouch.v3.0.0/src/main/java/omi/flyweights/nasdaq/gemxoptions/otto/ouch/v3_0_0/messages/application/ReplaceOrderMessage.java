package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.messages.application;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.OrderType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.PriceProtection;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.Tif;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Message;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.TextView;

/**
 * Represents the ReplaceOrderMessage message from the Otto protocol.
 *
 * <p>
 * Replace Order message is used to modify an existing order for both simple and complex instruments. It can also be used to alter price of the contra side of Cross Orders. The order to be replaced is identified by OrigClOrdId.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplaceOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replace Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 0;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 4;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 20;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 36;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 40;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #tif()} starts, from the message's start.
     */
    public static final int TIF_OFFSET = 49;

    /**
     * Where {@link #custAcct()} starts, from the message's start.
     */
    public static final int CUST_ACCT_OFFSET = 50;

    /**
     * Where {@link #priceProtection()} starts, from the message's start.
     */
    public static final int PRICE_PROTECTION_OFFSET = 60;

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView origClOrdIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView clOrdIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView custAcctView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplaceOrderMessage() {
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
     * Client Order Identifier of the order to be replaced. If no open order with such identifier is found, request is rejected.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origClOrdId() {
        return origClOrdIdView.wrap(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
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
     * Number of contracts
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("firmId=").append(firmId());
        builder.append(", origClOrdId=").append(origClOrdId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", quantity=").append(quantity());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", price=").append(price());
        Tif tif = tif();
        if (tif == null) {
            builder.append(", tif=").append(tifRaw());
        }
        else {
            builder.append(", tif=").append(tif.name());
        }
        builder.append(", custAcct=").append(custAcct());
        PriceProtection priceProtection = priceProtection();
        if (priceProtection == null) {
            builder.append(", priceProtection=").append(priceProtectionRaw());
        }
        else {
            builder.append(", priceProtection=").append(priceProtection.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
