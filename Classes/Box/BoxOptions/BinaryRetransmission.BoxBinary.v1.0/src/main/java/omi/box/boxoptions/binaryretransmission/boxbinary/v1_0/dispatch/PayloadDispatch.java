package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.dispatch;

import java.util.Optional;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Complex1SidedQuoteLongMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Complex2SidedQuoteLongMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexFlexInstrumentMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexMarketDepthLongMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexNonFlexInstrumentMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexOrderAuctionMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexOrderExpositionMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexOrderTradeCancelMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexOrderTradeMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.EndOfTransmissionMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ErrorMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.FlexOptionInstrumentMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.HeartbeatMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.LoginAcknowledgementMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.LoginMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.LogoutAcknowledgementMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.LogoutMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.NonFlexOptionInstrumentMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Option1SidedQuoteLongMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Option1SidedQuoteShortMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Option2SidedQuoteLongMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Option2SidedQuoteShortMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionAuctionMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionExpositionMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionMarketDepthLongMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionMarketDepthShortMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionOpeningPriceMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionRequestForQuoteMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionTradeCancelMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionTradeMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.RetransmissionBeginMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.RetransmissionEndMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.RetransmissionLineStatusMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.RetransmissionRequestMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.TradingStatusMessage;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 1L) {
            message = new LoginMessage();
        } else if (messageType == 2L) {
            message = new LoginAcknowledgementMessage();
        } else if (messageType == 3L) {
            message = new LogoutMessage();
        } else if (messageType == 4L) {
            message = new LogoutAcknowledgementMessage();
        } else if (messageType == 5L) {
            message = new RetransmissionRequestMessage();
        } else if (messageType == 6L) {
            message = new RetransmissionBeginMessage();
        } else if (messageType == 7L) {
            message = new RetransmissionEndMessage();
        } else if (messageType == 8L) {
            message = new RetransmissionLineStatusMessage();
        } else if (messageType == 9L) {
            message = new HeartbeatMessage();
        } else if (messageType == 11L) {
            message = new EndOfTransmissionMessage();
        } else if (messageType == 12L) {
            message = new ErrorMessage();
        } else if (messageType == 20L) {
            message = new NonFlexOptionInstrumentMessage();
        } else if (messageType == 21L) {
            message = new FlexOptionInstrumentMessage();
        } else if (messageType == 25L) {
            message = new ComplexNonFlexInstrumentMessage();
        } else if (messageType == 26L) {
            message = new ComplexFlexInstrumentMessage();
        } else if (messageType == 58L) {
            message = new OptionOpeningPriceMessage();
        } else if (messageType == 30L) {
            message = new OptionMarketDepthLongMessage();
        } else if (messageType == 40L) {
            message = new ComplexMarketDepthLongMessage();
        } else if (messageType == 32L) {
            message = new OptionMarketDepthShortMessage();
        } else if (messageType == 50L) {
            message = new Option2SidedQuoteLongMessage();
        } else if (messageType == 60L) {
            message = new Complex2SidedQuoteLongMessage();
        } else if (messageType == 52L) {
            message = new Option2SidedQuoteShortMessage();
        } else if (messageType == 70L) {
            message = new Option1SidedQuoteLongMessage();
        } else if (messageType == 80L) {
            message = new Complex1SidedQuoteLongMessage();
        } else if (messageType == 72L) {
            message = new Option1SidedQuoteShortMessage();
        } else if (messageType == 59L) {
            message = new OptionRequestForQuoteMessage();
        } else if (messageType == 90L) {
            message = new OptionTradeMessage();
        } else if (messageType == 91L) {
            message = new OptionTradeCancelMessage();
        } else if (messageType == 95L) {
            message = new ComplexOrderTradeMessage();
        } else if (messageType == 96L) {
            message = new ComplexOrderTradeCancelMessage();
        } else if (messageType == 100L) {
            message = new OptionAuctionMessage();
        } else if (messageType == 101L) {
            message = new OptionExpositionMessage();
        } else if (messageType == 105L) {
            message = new ComplexOrderAuctionMessage();
        } else if (messageType == 106L) {
            message = new ComplexOrderExpositionMessage();
        } else if (messageType == 110L) {
            message = new TradingStatusMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
