package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application;

import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums.ErrorNumber;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums.InformationOrErrorIndicator;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Codec;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Flyweight;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.TextView;

/**
 * Represents the ExchangeAnnouncementsMessage message from the MarketData protocol.
 *
 * <p>
 * Error and information messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExchangeAnnouncementsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Exchange Announcements Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 263;

    /**
     * Where {@link #marketNumberI()} starts, from the message's start.
     */
    public static final int MARKET_NUMBER_I_OFFSET = 0;

    /**
     * Where {@link #marketShardNumberI()} starts, from the message's start.
     */
    public static final int MARKET_SHARD_NUMBER_I_OFFSET = 4;

    /**
     * Where {@link #errorNumber()} starts, from the message's start.
     */
    public static final int ERROR_NUMBER_OFFSET = 8;

    /**
     * Where {@link #informationOrErrorIndicator()} starts, from the message's start.
     */
    public static final int INFORMATION_OR_ERROR_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #messageP250LengthByte()} starts, from the message's start.
     */
    public static final int MESSAGE_P250_LENGTH_BYTE_OFFSET = 13;

    /**
     * Where {@link #messageP250Characters()} starts, from the message's start.
     */
    public static final int MESSAGE_P250_CHARACTERS_OFFSET = 14;

    private final TextView messageP250CharactersView = new TextView(249, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExchangeAnnouncementsMessage() {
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
     * Indicates the market number on which an announcement was generated.
     *
     * @return the value
     */
    public int marketNumberI() {
        return Codec.getIntLE(buffer, offset + MARKET_NUMBER_I_OFFSET);
    }

    /**
     * Indicates the market shard number on which you would like to re-request data from.
     *
     * @return the value
     */
    public int marketShardNumberI() {
        return Codec.getIntLE(buffer, offset + MARKET_SHARD_NUMBER_I_OFFSET);
    }

    /**
     * This is the error number of the associated error message.
     *
     * @return the value, or null when the protocol declares none for {@link #errorNumberRaw()}
     */
    public ErrorNumber errorNumber() {
        return ErrorNumber.get(errorNumberRaw());
    }

    /**
     * This is the error number of the associated error message.
     *
     * @return the value as it was sent
     */
    public int errorNumberRaw() {
        return Codec.getIntLE(buffer, offset + ERROR_NUMBER_OFFSET);
    }

    /**
     * 0 - information message, 1 - error message.
     *
     * @return the value, or null when the protocol declares none for {@link #informationOrErrorIndicatorRaw()}
     */
    public InformationOrErrorIndicator informationOrErrorIndicator() {
        return InformationOrErrorIndicator.get(informationOrErrorIndicatorRaw());
    }

    /**
     * 0 - information message, 1 - error message.
     *
     * @return the value as it was sent
     */
    public short informationOrErrorIndicatorRaw() {
        return (short) (buffer.getByte(offset + INFORMATION_OR_ERROR_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Count of characters in Message P 250
     *
     * @return the value
     */
    public short messageP250LengthByte() {
        return (short) (buffer.getByte(offset + MESSAGE_P250_LENGTH_BYTE_OFFSET) & 0xFF);
    }

    /**
     * A Description of the error.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView messageP250Characters() {
        return messageP250CharactersView.wrap(buffer, offset + MESSAGE_P250_CHARACTERS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketNumberI=").append(marketNumberI());
        builder.append(", marketShardNumberI=").append(marketShardNumberI());
        ErrorNumber errorNumber = errorNumber();
        if (errorNumber == null) {
            builder.append(", errorNumber=").append(errorNumberRaw());
        }
        else {
            builder.append(", errorNumber=").append(errorNumber.name());
        }
        InformationOrErrorIndicator informationOrErrorIndicator = informationOrErrorIndicator();
        if (informationOrErrorIndicator == null) {
            builder.append(", informationOrErrorIndicator=").append(informationOrErrorIndicatorRaw());
        }
        else {
            builder.append(", informationOrErrorIndicator=").append(informationOrErrorIndicator.name());
        }
        builder.append(", messageP250LengthByte=").append(messageP250LengthByte());
        builder.append(", messageP250Characters=").append(messageP250Characters());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
