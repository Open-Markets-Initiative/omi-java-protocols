package omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.messages.application;

import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Codec;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Flyweight;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Message;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.TextView;

/**
 * Represents the BcastAssetMstrChgMessage message from the OrderEntry protocol.
 *
 * <p>
 * Bcast Asset Mstr Chg, carried in the MS_DOWNLOAD_ASSET structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BcastAssetMstrChgMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bcast Asset Mstr Chg Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 392;

    /**
     * Where {@link #noOfRecords()} starts, from the message's start.
     */
    public static final int NO_OF_RECORDS_OFFSET = 0;

    /**
     * Where {@link #assetName()} starts, from the message's start.
     */
    public static final int ASSET_NAME_OFFSET = 2;

    /**
     * Where {@link #precision()} starts, from the message's start.
     */
    public static final int PRECISION_OFFSET = 12;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 14;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 18;

    /**
     * Where {@link #multiplier()} starts, from the message's start.
     */
    public static final int MULTIPLIER_OFFSET = 22;

    /**
     * Where {@link #foreignInterestRate()} starts, from the message's start.
     */
    public static final int FOREIGN_INTEREST_RATE_OFFSET = 26;

    private final TextView assetNameView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BcastAssetMstrChgMessage() {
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
     * This field contains the number of records sent for updation
     *
     * @return the value
     */
    public short noOfRecords() {
        return Codec.getShortBE(buffer, offset + NO_OF_RECORDS_OFFSET);
    }

    /**
     * This field contains the name of the asset
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView assetName() {
        return assetNameView.wrap(buffer, offset + ASSET_NAME_OFFSET);
    }

    /**
     * This field contains the digits after decimal to be allowed for all price related fields for the contracts on this Asset
     *
     * @return the character
     */
    public char precision() {
        return (char) (buffer.getByte(offset + PRECISION_OFFSET) & 0xFF);
    }

    /**
     * This field contains value of volatility
     *
     * @return the value
     */
    public int volatility() {
        return Codec.getIntBE(buffer, offset + VOLATILITY_OFFSET);
    }

    /**
     * This field contains the token number of the Asset
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * This field contains the value by which each lot of the contract over this symbol is multiplied to get actual quantity of the request
     *
     * @return the value
     */
    public int multiplier() {
        return Codec.getIntBE(buffer, offset + MULTIPLIER_OFFSET);
    }

    /**
     * This field contains value of foreign interest rate
     *
     * @return the value
     */
    public short foreignInterestRate() {
        return Codec.getShortBE(buffer, offset + FOREIGN_INTEREST_RATE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("noOfRecords=").append(noOfRecords());
        builder.append(", assetName=").append(assetName());
        builder.append(", precision=").append(precision());
        builder.append(", volatility=").append(volatility());
        builder.append(", token=").append(token());
        builder.append(", multiplier=").append(multiplier());
        builder.append(", foreignInterestRate=").append(foreignInterestRate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
