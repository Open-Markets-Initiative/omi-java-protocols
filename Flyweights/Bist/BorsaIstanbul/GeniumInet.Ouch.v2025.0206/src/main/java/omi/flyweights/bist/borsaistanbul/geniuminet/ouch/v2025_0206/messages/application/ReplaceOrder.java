package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.messages.application;

import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.ClientCategory;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.ReplaceOpenClose;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Codec;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Flyweight;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Message;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.TextView;

/**
 * Represents the ReplaceOrder message from the GeniumInet protocol.
 *
 * <p>
 * Modifies an existing order entered via OUCH. The response is an Order Replaced message if the modification was successful, or an Order Rejected message if the replace failed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplaceOrder extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replace Order";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 121;

    /**
     * Where {@link #existingOrderToken()} starts, from the message's start.
     */
    public static final int EXISTING_ORDER_TOKEN_OFFSET = 0;

    /**
     * Where {@link #replacementOrderToken()} starts, from the message's start.
     */
    public static final int REPLACEMENT_ORDER_TOKEN_OFFSET = 14;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 28;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 36;

    /**
     * Where {@link #replaceOpenClose()} starts, from the message's start.
     */
    public static final int REPLACE_OPEN_CLOSE_OFFSET = 40;

    /**
     * Where {@link #clientAccount()} starts, from the message's start.
     */
    public static final int CLIENT_ACCOUNT_OFFSET = 41;

    /**
     * Where {@link #customerInfo()} starts, from the message's start.
     */
    public static final int CUSTOMER_INFO_OFFSET = 57;

    /**
     * Where {@link #exchangeInfoAlpha()} starts, from the message's start.
     */
    public static final int EXCHANGE_INFO_ALPHA_OFFSET = 72;

    /**
     * Where {@link #displayQuantity()} starts, from the message's start.
     */
    public static final int DISPLAY_QUANTITY_OFFSET = 104;

    /**
     * Where {@link #clientCategory()} starts, from the message's start.
     */
    public static final int CLIENT_CATEGORY_OFFSET = 112;

    /**
     * Where {@link #reservedNumericUnsigned()} starts, from the message's start.
     */
    public static final int RESERVED_NUMERIC_UNSIGNED_OFFSET = 113;

    private final TextView existingOrderTokenView = new TextView(14, (byte) ' ', false, true);

    private final TextView replacementOrderTokenView = new TextView(14, (byte) ' ', false, true);

    private final TextView clientAccountView = new TextView(16, (byte) ' ', false, true);

    private final TextView customerInfoView = new TextView(15, (byte) ' ', false, true);

    private final TextView exchangeInfoAlphaView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplaceOrder() {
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
     * Should be the Order Token from the original Enter Order, not from any intermediate replaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView existingOrderToken() {
        return existingOrderTokenView.wrap(buffer, offset + EXISTING_ORDER_TOKEN_OFFSET);
    }

    /**
     * Client-generated replacement order identifier. Must not be a token previously used in Enter Order or Replace Order transactions
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView replacementOrderToken() {
        return replacementOrderTokenView.wrap(buffer, offset + REPLACEMENT_ORDER_TOKEN_OFFSET);
    }

    /**
     * Order quantity. Must be a multiple of the Round Lot Size for the order book
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Signed integer price. Number of decimals and allowed tick steps are given by the Order book Directory message in ITCH
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Position update for the account
     *
     * @return the value, or null when the protocol declares none for {@link #replaceOpenCloseRaw()}
     */
    public ReplaceOpenClose replaceOpenClose() {
        return ReplaceOpenClose.get(replaceOpenCloseRaw());
    }

    /**
     * Position update for the account
     *
     * @return the value as it was sent
     */
    public short replaceOpenCloseRaw() {
        return (short) (buffer.getByte(offset + REPLACE_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Pass-thru field. Mandatory for Fund orders (Agency/Fund Code). Account Info should use this field for the derivatives market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientAccount() {
        return clientAccountView.wrap(buffer, offset + CLIENT_ACCOUNT_OFFSET);
    }

    /**
     * Pass-thru client reference field. Non-printable ASCII characters should not exist in this field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView customerInfo() {
        return customerInfoView.wrap(buffer, offset + CUSTOMER_INFO_OFFSET);
    }

    /**
     * Client account number. Only the first 16 bytes are used. Account Info should use this field for the equity market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeInfoAlpha() {
        return exchangeInfoAlphaView.wrap(buffer, offset + EXCHANGE_INFO_ALPHA_OFFSET);
    }

    /**
     * Display quantity if reserved order, otherwise set to zero (0)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long displayQuantity() {
        return Codec.getLongBE(buffer, offset + DISPLAY_QUANTITY_OFFSET);
    }

    /**
     * Type of client. Not used by the derivatives market
     *
     * @return the value, or null when the protocol declares none for {@link #clientCategoryRaw()}
     */
    public ClientCategory clientCategory() {
        return ClientCategory.get(clientCategoryRaw());
    }

    /**
     * Type of client. Not used by the derivatives market
     *
     * @return the value as it was sent
     */
    public short clientCategoryRaw() {
        return (short) (buffer.getByte(offset + CLIENT_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long reservedNumericUnsigned() {
        return Codec.getLongBE(buffer, offset + RESERVED_NUMERIC_UNSIGNED_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("existingOrderToken=").append(existingOrderToken());
        builder.append(", replacementOrderToken=").append(replacementOrderToken());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", price=").append(price());
        ReplaceOpenClose replaceOpenClose = replaceOpenClose();
        if (replaceOpenClose == null) {
            builder.append(", replaceOpenClose=").append(replaceOpenCloseRaw());
        }
        else {
            builder.append(", replaceOpenClose=").append(replaceOpenClose.name());
        }
        builder.append(", clientAccount=").append(clientAccount());
        builder.append(", customerInfo=").append(customerInfo());
        builder.append(", exchangeInfoAlpha=").append(exchangeInfoAlpha());
        builder.append(", displayQuantity=").append(Long.toUnsignedString(displayQuantity()));
        ClientCategory clientCategory = clientCategory();
        if (clientCategory == null) {
            builder.append(", clientCategory=").append(clientCategoryRaw());
        }
        else {
            builder.append(", clientCategory=").append(clientCategory.name());
        }
        builder.append(", reservedNumericUnsigned=").append(Long.toUnsignedString(reservedNumericUnsigned()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
